import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Stock {
    private final String ticker;
    private final List<PriceRecord> records;

    public Stock(String ticker) {
        if (ticker == null || ticker.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticker cannot be empty.");
        }
        this.ticker = ticker.trim().toUpperCase();
        this.records = new ArrayList<>();
    }

    public String getTicker() { return ticker; }

    // Returns a copy so outside classes cannot accidentally change stored data.
    public List<PriceRecord> getRecords() {
        return new ArrayList<>(records);
    }

    public void addRecord(PriceRecord record) {
        if (record != null) records.add(record);
    }

    // Both boundary dates are included in the results.
    public List<PriceRecord> getRecordsBetween(LocalDate startDate, LocalDate endDate) {
        List<PriceRecord> filteredRecords = new ArrayList<>();
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            return filteredRecords;
        }
        for (PriceRecord record : records) {
            if (!record.getDate().isBefore(startDate)
                    && !record.getDate().isAfter(endDate)) {
                filteredRecords.add(record);
            }
        }
        return filteredRecords;
    }
}
