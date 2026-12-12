import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class MarketDataManager {
    private final Map<String, Stock> stocks;

    public MarketDataManager() {
        stocks = new HashMap<>();
    }

    public void loadData(String folderPath) {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Data folder not found: " + folderPath);
            return;
        }

        File[] files = folder.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("No files found in the data folder.");
            return;
        }

        int loadedCount = 0;
        for (File file : files) {
            if (file.isFile() && file.getName().toLowerCase().endsWith(".csv")) {
                if (loadStockFile(file)) loadedCount++;
            }
        }
        if (loadedCount == 0) {
            System.out.println("No stock CSV files were successfully loaded.");
        }
    }

    private boolean loadStockFile(File file) {
        String fileName = file.getName();
        String ticker = fileName.substring(0, fileName.lastIndexOf('.'))
                .split("_")[0].trim().toUpperCase();
        Stock stock = new Stock(ticker);
        int recordsLoaded = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip the CSV header.
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 6) {
                    System.out.println("Skipping incomplete row in " + fileName);
                    continue;
                }
                try {
                    LocalDate date = LocalDate.parse(parts[0].trim());
                    double open = Double.parseDouble(parts[1].trim());
                    double high = Double.parseDouble(parts[2].trim());
                    double low = Double.parseDouble(parts[3].trim());
                    double close = Double.parseDouble(parts[4].trim());
                    long volume = Long.parseLong(parts[5].trim());
                    stock.addRecord(new PriceRecord(date, open, high, low, close, volume));
                    recordsLoaded++;
                } catch (RuntimeException e) {
                    System.out.println("Skipping invalid row in " + fileName + ": " + line);
                }
            }
            if (recordsLoaded == 0) {
                System.out.println("No valid records found in " + fileName);
                return false;
            }
            stocks.put(ticker, stock);
            System.out.println("Loaded " + ticker + " with " + recordsLoaded + " records.");
            return true;
        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName + " (" + e.getMessage() + ")");
            return false;
        }
    }

    public Stock getStock(String ticker) {
        if (ticker == null) return null;
        return stocks.get(ticker.trim().toUpperCase());
    }

    public boolean hasStock(String ticker) {
        return getStock(ticker) != null;
    }

    public Map<String, Stock> getStocks() {
        return new HashMap<>(stocks);
    }
}
