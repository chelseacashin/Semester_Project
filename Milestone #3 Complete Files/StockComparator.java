import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StockComparator {
    private final MarketAnalyzer analyzer;

    public StockComparator() {
        analyzer = new MarketAnalyzer();
    }

    public void compareStocks(List<Stock> stocks, LocalDate startDate, LocalDate endDate) {
        List<String> tickers = new ArrayList<>();
        List<MarketAnalysisResult> results = new ArrayList<>();

        for (Stock stock : stocks) {
            List<PriceRecord> records = stock.getRecordsBetween(startDate, endDate);
            if (records.isEmpty()) {
                System.out.println("No data available for " + stock.getTicker() + " in that period.");
                continue;
            }
            records.sort(Comparator.comparing(PriceRecord::getDate));
            MarketAnalysisResult result = analyzer.analyze(records);
            if (result != null) {
                tickers.add(stock.getTicker());
                results.add(result);
            }
        }

        if (results.size() < 2) {
            System.out.println("At least two stocks with available data are required for comparison.");
            return;
        }

        System.out.println("\nSTOCK COMPARISON");
        System.out.println("Period: " + startDate + " - " + endDate);
        System.out.printf("%-20s", "Metric");
        for (String ticker : tickers) System.out.printf("%15s", ticker);
        System.out.println();
        printMetric("Period Return", results, 1);
        printMetric("Average Price", results, 2);
        printMetric("Highest Price", results, 3);
        printMetric("Lowest Price", results, 4);
        printMetric("Average Volume", results, 5);
    }

    private void printMetric(String label, List<MarketAnalysisResult> results, int metric) {
        System.out.printf("%-20s", label);
        for (MarketAnalysisResult result : results) {
            switch (metric) {
                case 1: System.out.printf("%+14.2f%% ", result.getPercentagePriceChange()); break;
                case 2: System.out.printf("$%14.2f", result.getAverageClosingPrice()); break;
                case 3: System.out.printf("$%14.2f", result.getHighestClosingPrice()); break;
                case 4: System.out.printf("$%14.2f", result.getLowestClosingPrice()); break;
                case 5: System.out.printf("%,15.0f", result.getAverageTradingVolume()); break;
                default: break;
            }
        }
        System.out.println();
    }
}
