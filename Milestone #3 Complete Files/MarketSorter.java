import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MarketSorter {
    public List<PriceRecord> sortByDate(List<PriceRecord> records) {
        List<PriceRecord> sorted = new ArrayList<>(records);
        sorted.sort(Comparator.comparing(PriceRecord::getDate));
        return sorted;
    }

    public List<PriceRecord> sortByPrice(List<PriceRecord> records) {
        List<PriceRecord> sorted = new ArrayList<>(records);
        sorted.sort(Comparator.comparingDouble(PriceRecord::getClose).reversed());
        return sorted;
    }

    public List<PriceRecord> sortByVolume(List<PriceRecord> records) {
        List<PriceRecord> sorted = new ArrayList<>(records);
        sorted.sort(Comparator.comparingLong(PriceRecord::getVolume).reversed());
        return sorted;
    }
}
