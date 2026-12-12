import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MarketAnalyzer {
    public MarketAnalysisResult analyze(List<PriceRecord> records) {
        if (records == null || records.isEmpty()) return null;

        // Sort a copy so percentage changes are calculated chronologically.
        List<PriceRecord> ordered = new ArrayList<>(records);
        ordered.sort(Comparator.comparing(PriceRecord::getDate));

        double highest = ordered.get(0).getClose();
        double lowest = ordered.get(0).getClose();
        double totalClose = 0;
        double totalVolume = 0;
        double bestChange = Double.NEGATIVE_INFINITY;
        double worstChange = Double.POSITIVE_INFINITY;
        PriceRecord bestDay = ordered.get(0);
        PriceRecord worstDay = ordered.get(0);

        for (int i = 0; i < ordered.size(); i++) {
            PriceRecord current = ordered.get(i);
            double close = current.getClose();
            highest = Math.max(highest, close);
            lowest = Math.min(lowest, close);
            totalClose += close;
            totalVolume += current.getVolume();

            if (i > 0) {
                double previousClose = ordered.get(i - 1).getClose();
                if (previousClose != 0) {
                    double dailyChange = ((close - previousClose) / previousClose) * 100.0;
                    if (dailyChange > bestChange) {
                        bestChange = dailyChange;
                        bestDay = current;
                    }
                    if (dailyChange < worstChange) {
                        worstChange = dailyChange;
                        worstDay = current;
                    }
                }
            }
        }

        if (bestChange == Double.NEGATIVE_INFINITY) bestChange = 0;
        if (worstChange == Double.POSITIVE_INFINITY) worstChange = 0;

        double firstClose = ordered.get(0).getClose();
        double lastClose = ordered.get(ordered.size() - 1).getClose();
        double periodChange = firstClose == 0 ? 0
                : ((lastClose - firstClose) / firstClose) * 100.0;

        return new MarketAnalysisResult(highest, lowest,
                totalClose / ordered.size(), periodChange,
                totalVolume / ordered.size(), bestDay.getDate(), bestChange,
                worstDay.getDate(), worstChange);
    }
}
