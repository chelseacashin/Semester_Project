import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

/**
 * Uses OpenAI to explain a comparison based only on statistics calculated
 * from the project's historical CSV data.
 */
public class AIStockComparator {
    private final MarketAnalyzer analyzer;

    public AIStockComparator() {
        analyzer = new MarketAnalyzer();
    }

    public void generateComparison(List<Stock> stocks,
                                  LocalDate startDate, LocalDate endDate) {
        List<String> stockInformation = new ArrayList<>();

        for (Stock stock : stocks) {
            List<PriceRecord> records = stock.getRecordsBetween(startDate, endDate);
            if (records.isEmpty()) {
                System.out.println("No data available for " + stock.getTicker()
                        + " in that period.");
                continue;
            }

            records.sort(Comparator.comparing(PriceRecord::getDate));
            MarketAnalysisResult result = analyzer.analyze(records);
            if (result == null) continue;

            String information = String.format(
                    "%s: Period return: %.2f%%; average closing price: $%.2f; "
                            + "highest closing price: $%.2f; lowest closing price: $%.2f; "
                            + "average daily trading volume: %.0f; records: %d",
                    stock.getTicker(), result.getPercentagePriceChange(),
                    result.getAverageClosingPrice(), result.getHighestClosingPrice(),
                    result.getLowestClosingPrice(), result.getAverageTradingVolume(),
                    records.size());
            stockInformation.add(information);
        }

        if (stockInformation.size() < 2) {
            System.out.println("At least two stocks with available data are required.");
            return;
        }

        String prompt = "You are explaining historical stock data for an educational "
                + "programming project. Compare the following calculated statistics "
                + "for the period " + startDate + " through " + endDate + ".\n\n"
                + String.join("\n", stockInformation)
                + "\n\nExplain which stock had the strongest historical period return, "
                + "compare average closing prices and trading volumes, and describe "
                + "the difference between each stock's highest and lowest closing prices. "
                + "Point out meaningful similarities and differences. Use only the "
                + "statistics supplied here. Do not invent data, predict future prices, "
                + "or tell the user what to buy or sell. Make clear that past performance "
                + "does not guarantee future results. Use straightforward language.";

        try {
            OpenAIClient client = OpenAIOkHttpClient.fromEnv();
            ResponseCreateParams params = ResponseCreateParams.builder()
                    .input(prompt)
                    .model("gpt-6.3-astra")
                    .build();

            Response response = client.responses().create(params);

            System.out.println("\n================================");
            System.out.println("       AI STOCK COMPARISON");
            System.out.println("================================\n");
            response.outputOrThrow().stream()
                    .flatMap(item -> item.message().stream())
                    .flatMap(message -> message.contentOrThrow().stream())
                    .flatMap(content -> content.outputText().stream())
                    .forEach(outputText ->
                            System.out.println(outputText.text()));

        } catch (Exception e) {
            System.out.println("Unable to generate the AI comparison.");
            System.out.println("Check that OPENAI_API_KEY is configured and that your "
                    + "API account can make requests.");
            System.out.println("Details: " + e.getMessage());
        }
    }
}
