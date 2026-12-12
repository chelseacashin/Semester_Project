import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MarketTerminal {
    private final MarketDataManager dataManager;
    private final MarketAnalyzer analyzer;
    private final Scanner scanner;
    private final Watchlist watchlist;
    private final StockComparator stockComparator;
    private final MarketSorter sorter;

    public MarketTerminal() {
        dataManager = new MarketDataManager();
        analyzer = new MarketAnalyzer();
        scanner = new Scanner(System.in);
        watchlist = new Watchlist(dataManager);
        stockComparator = new StockComparator();
        sorter = new MarketSorter();
    }

    public void start() {
        dataManager.loadData("data");
        boolean running = true;
        while (running) {
            System.out.println("\n================================");
            System.out.println("      MINI MARKET TERMINAL");
            System.out.println("================================");
            System.out.println("1. Search Stock");
            System.out.println("2. View Historical Data");
            System.out.println("3. Analyze Stock");
            System.out.println("4. Compare Stocks");
            System.out.println("5. View Watchlist");
            System.out.println("6. Manage Watchlist");
            System.out.println("7. Sort and Filter Historical Data");
            System.out.println("8. AI Stock Comparison");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": searchStock(); break;
                case "2": viewHistoricalData(); break;
                case "3": analyzeStock(); break;
                case "4": compareStocks(); break;
                case "5": watchlist.displayWatchlist(); break;
                case "6": manageWatchlist(); break;
                case "7": sortHistoricalData(); break;
                case "8": aiStockComparison(); break;
                case "0": running = false; System.out.println("Exiting program."); break;
                default: System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void searchStock() {
        Stock stock = selectStock();
        if (stock != null) {
            System.out.println("Stock found: " + stock.getTicker());
            System.out.println("Historical records available: " + stock.getRecords().size());
        }
    }

    private void viewHistoricalData() {
        Stock stock = selectStock();
        if (stock == null) return;
        System.out.println("\nHistorical Data for " + stock.getTicker());
        System.out.println("--------------------------------");
        for (PriceRecord record : sorter.sortByDate(stock.getRecords())) {
            System.out.println(record);
        }
    }

    private void analyzeStock() {
        Stock stock = selectStock();
        if (stock == null) return;
        LocalDate[] dates = selectDateRange();
        if (dates == null) return;
        List<PriceRecord> records = stock.getRecordsBetween(dates[0], dates[1]);
        if (records.isEmpty()) {
            System.out.println("No historical records found for that date range.");
            return;
        }
        displayAnalysis(stock.getTicker(), dates[0], dates[1], analyzer.analyze(records));
    }

    private void compareStocks() {
        System.out.println("Enter at least two ticker symbols separated by commas.");
        System.out.println("Example: AAPL, NVDA, MSFT");
        System.out.print("Tickers: ");
        String input = scanner.nextLine();
        String[] symbols = input.split(",");
        List<Stock> selectedStocks = new ArrayList<>();

        for (String symbol : symbols) {
            String ticker = symbol.trim().toUpperCase();
            if (ticker.isEmpty()) continue;
            Stock stock = dataManager.getStock(ticker);
            if (stock == null) {
                System.out.println("Invalid ticker symbol: " + ticker);
                return;
            }
            if (!selectedStocks.contains(stock)) selectedStocks.add(stock);
        }
        if (selectedStocks.size() < 2) {
            System.out.println("Please select at least two different stocks.");
            return;
        }
        LocalDate[] dates = selectDateRange();
        if (dates == null) return;
        stockComparator.compareStocks(selectedStocks, dates[0], dates[1]);
    }

    private void aiStockComparison() {
        System.out.println("Enter at least two ticker symbols separated by commas.");
        System.out.println("Example: AAPL, MSFT");
        System.out.print("Tickers: ");
        String input = scanner.nextLine();
        String[] symbols = input.split(",");
        List<Stock> selectedStocks = new ArrayList<>();

        for (String symbol : symbols) {
            String ticker = symbol.trim().toUpperCase();
            if (ticker.isEmpty()) continue;
            Stock stock = dataManager.getStock(ticker);
            if (stock == null) {
                System.out.println("Invalid ticker symbol: " + ticker);
                return;
            }
            if (!selectedStocks.contains(stock)) selectedStocks.add(stock);
        }

        if (selectedStocks.size() < 2) {
            System.out.println("Please select at least two different stocks.");
            return;
        }

        LocalDate[] dates = selectDateRange();
        if (dates == null) return;

        AIStockComparator aiComparator = new AIStockComparator();
        aiComparator.generateComparison(selectedStocks, dates[0], dates[1]);
    }

    private void manageWatchlist() {
        boolean managing = true;
        while (managing) {
            System.out.println("\nMANAGE WATCHLIST");
            System.out.println("1. Add Stock");
            System.out.println("2. Remove Stock");
            System.out.println("3. View Watchlist");
            System.out.println("0. Back to Main Menu");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": System.out.print("Enter ticker symbol: "); watchlist.addStock(scanner.nextLine()); break;
                case "2": System.out.print("Enter ticker symbol: "); watchlist.removeStock(scanner.nextLine()); break;
                case "3": watchlist.displayWatchlist(); break;
                case "0": managing = false; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void sortHistoricalData() {
        Stock stock = selectStock();
        if (stock == null) return;
        LocalDate[] dates = selectDateRange();
        if (dates == null) return;
        List<PriceRecord> records = stock.getRecordsBetween(dates[0], dates[1]);
        if (records.isEmpty()) {
            System.out.println("No historical records found for that date range.");
            return;
        }

        System.out.println("\nSORT HISTORICAL DATA");
        System.out.println("1. Date (Oldest to Newest)");
        System.out.println("2. Closing Price (Highest to Lowest)");
        System.out.println("3. Trading Volume (Highest to Lowest)");
        System.out.print("Select a sorting option: ");
        String choice = scanner.nextLine().trim();
        List<PriceRecord> sortedRecords;
        switch (choice) {
            case "1": sortedRecords = sorter.sortByDate(records); break;
            case "2": sortedRecords = sorter.sortByPrice(records); break;
            case "3": sortedRecords = sorter.sortByVolume(records); break;
            default: System.out.println("Invalid sorting option."); return;
        }
        System.out.println("\nSorted Historical Data for " + stock.getTicker());
        System.out.println("--------------------------------");
        for (PriceRecord record : sortedRecords) System.out.println(record);
    }

    private Stock selectStock() {
        System.out.print("Enter ticker symbol: ");
        String ticker = scanner.nextLine().trim().toUpperCase();
        Stock stock = dataManager.getStock(ticker);
        if (stock == null) System.out.println("Invalid ticker symbol.");
        return stock;
    }

    private LocalDate[] selectDateRange() {
        try {
            System.out.print("Enter start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine().trim());
            System.out.print("Enter end date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine().trim());
            if (startDate.isAfter(endDate)) {
                System.out.println("Invalid date range. Start date must not be after end date.");
                return null;
            }
            return new LocalDate[]{startDate, endDate};
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return null;
        }
    }

    private void displayAnalysis(String ticker, LocalDate startDate,
                                 LocalDate endDate, MarketAnalysisResult result) {
        System.out.println("\n================================");
        System.out.println("          STOCK ANALYSIS");
        System.out.println("================================");
        System.out.println("Ticker: " + ticker);
        System.out.println("Period: " + startDate + " - " + endDate);
        System.out.printf("Highest Closing Price:   $%.2f%n", result.getHighestClosingPrice());
        System.out.printf("Lowest Closing Price:    $%.2f%n", result.getLowestClosingPrice());
        System.out.printf("Average Closing Price:   $%.2f%n", result.getAverageClosingPrice());
        System.out.printf("Price Change:             %+.2f%%%n", result.getPercentagePriceChange());
        System.out.printf("Average Trading Volume:  %,.0f%n", result.getAverageTradingVolume());
        System.out.printf("Best Trading Day:         %s (%+.2f%%)%n", result.getBestTradingDay(), result.getBestTradingDayChange());
        System.out.printf("Worst Trading Day:        %s (%+.2f%%)%n", result.getWorstTradingDay(), result.getWorstTradingDayChange());
    }
}
