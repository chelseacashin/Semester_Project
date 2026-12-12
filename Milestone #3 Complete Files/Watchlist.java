import java.util.ArrayList;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Watchlist {
    private final Set<String> tickers;
    private final MarketDataManager dataManager;

    public Watchlist(MarketDataManager dataManager) {
        this.dataManager = dataManager;
        this.tickers = new TreeSet<>();
    }

    public void addStock(String ticker) {
        if (ticker == null || ticker.trim().isEmpty()) {
            System.out.println("Please enter a ticker symbol.");
            return;
        }
        ticker = ticker.trim().toUpperCase();
        if (!dataManager.hasStock(ticker)) {
            System.out.println("Invalid ticker symbol.");
        } else if (tickers.add(ticker)) {
            System.out.println(ticker + " added to watchlist.");
        } else {
            System.out.println(ticker + " is already in your watchlist.");
        }
    }

    public void removeStock(String ticker) {
        if (ticker == null || ticker.trim().isEmpty()) {
            System.out.println("Please enter a ticker symbol.");
            return;
        }
        ticker = ticker.trim().toUpperCase();
        if (tickers.remove(ticker)) {
            System.out.println(ticker + " removed from watchlist.");
        } else {
            System.out.println(ticker + " is not in your watchlist.");
        }
    }

    public void displayWatchlist() {
        if (tickers.isEmpty()) {
            System.out.println("Your watchlist is empty.");
            return;
        }

        System.out.println("\nMY WATCHLIST");
        System.out.printf("%-10s %22s %12s%n", "Ticker", "Latest Available Price", "Change");
        System.out.println("--------------------------------------------------------------");

        for (String ticker : tickers) {
            Stock stock = dataManager.getStock(ticker);
            if (stock == null) continue;
            ArrayList<PriceRecord> records = new ArrayList<>(stock.getRecords());
            records.sort(Comparator.comparing(PriceRecord::getDate));
            if (records.isEmpty()) {
                System.out.printf("%-10s %22s %12s%n", ticker, "N/A", "N/A");
                continue;
            }
            PriceRecord latest = records.get(records.size() - 1);
            String changeText = "N/A";
            if (records.size() > 1) {
                double previousClose = records.get(records.size() - 2).getClose();
                if (previousClose != 0) {
                    double change = ((latest.getClose() - previousClose) / previousClose) * 100.0;
                    changeText = String.format("%+.2f%%", change);
                }
            }
            System.out.printf("%-10s $%21.2f %12s%n", ticker, latest.getClose(), changeText);
        }
    }
}
