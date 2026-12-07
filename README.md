# Milestone 2 – Mini Market Terminal: Stock Market Information
**Chelsea Cashin and Samuel Vasquez-Maces**

## UML

```text
class Main {
    + main(args: String[]): void
}

class MarketTerminal {
    - dataManager: MarketDataManager
    - analyzer: MarketAnalyzer
    - scanner: Scanner
    - watchlist: Watchlist
    - stockComparator: StockComparator
    - sorter: MarketSorter

    + MarketTerminal()
    + start(): void
    - searchStock(): void
    - viewHistoricalData(): void
    - analyzeStock(): void
    - compareStocks(): void
    - manageWatchlist(): void
    - sortHistoricalData(): void
    - selectStock(): Stock
    - selectDateRange(): LocalDate[]
    - displayAnalysis(...): void
}

class MarketDataManager {
    - stocks: Map<String, Stock>

    + MarketDataManager()
    + loadData(folderPath: String): void
    - loadStockFile(file: File): boolean
    + getStock(ticker: String): Stock
    + hasStock(ticker: String): boolean
    + getStocks(): Map<String, Stock>
}

class Stock {
    - ticker: String
    - records: List<PriceRecord>

    + Stock(ticker: String)
    + getTicker(): String
    + getRecords(): List<PriceRecord>
    + addRecord(record: PriceRecord): void
    + getRecordsBetween(startDate, endDate): List<PriceRecord>
}

class PriceRecord {
    - date: LocalDate
    - open: double
    - high: double
    - low: double
    - close: double
    - volume: long

    + PriceRecord(...)
    + getDate(): LocalDate
    + getOpen(): double
    + getHigh(): double
    + getLow(): double
    + getClose(): double
    + getVolume(): long
    + toString(): String
}

class MarketAnalyzer {
    + analyze(records: List<PriceRecord>): MarketAnalysisResult
}

class MarketAnalysisResult {
    - highestClosingPrice: double
    - lowestClosingPrice: double
    - averageClosingPrice: double
    - percentagePriceChange: double
    - averageTradingVolume: double
    - bestTradingDay: LocalDate
    - bestTradingDayChange: double
    - worstTradingDay: LocalDate
    - worstTradingDayChange: double

    + MarketAnalysisResult(...)
    + getHighestClosingPrice(): double
    + getLowestClosingPrice(): double
    + getAverageClosingPrice(): double
    + getPercentagePriceChange(): double
    + getAverageTradingVolume(): double
    + getBestTradingDay(): LocalDate
    + getBestTradingDayChange(): double
    + getWorstTradingDay(): LocalDate
    + getWorstTradingDayChange(): double
}

class Watchlist {
    - tickers: Set<String>
    - dataManager: MarketDataManager

    + Watchlist(dataManager: MarketDataManager)
    + addStock(ticker: String): void
    + removeStock(ticker: String): void
    + displayWatchlist(): void
}

class StockComparator {
    - analyzer: MarketAnalyzer

    + StockComparator()
    + compareStocks(stocks, startDate, endDate): void
    - printMetric(label, results, metric): void
}

class MarketSorter {
    + sortByDate(records): List<PriceRecord>
    + sortByPrice(records): List<PriceRecord>
    + sortByVolume(records): List<PriceRecord>
}
```

## Flow of Program Running

```text
Main --> MarketTerminal

MarketTerminal --> MarketDataManager

MarketDataManager "1" --> "0..*" Stock

Stock "1" o-- "0..*" PriceRecord

MarketTerminal --> MarketAnalyzer

MarketAnalyzer --> PriceRecord : uses

MarketAnalyzer --> MarketAnalysisResult

MarketTerminal --> Watchlist

Watchlist --> MarketDataManager

MarketTerminal --> StockComparator

StockComparator --> MarketAnalyzer

StockComparator --> Stock : compares

MarketTerminal --> MarketSorter

MarketSorter --> PriceRecord : sorts
```

## Explain

This Java application loads historical stock market data from CSV files and allows users to search for stocks, view historical data, and analyze stock performance over a selected date range.

For Milestone 2, the application was expanded to include a personal watchlist, stock comparison, and sorting and filtering features. Users can add or remove stocks from their watchlist, view the latest available stock prices and percentage changes, compare multiple stocks over a selected period, and organize historical stock records using different sorting options.

All features continue to use the local historical stock data provided by the instructor.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Make sure the `data` folder is located in the main project folder and is named exactly `data`.
3. Make sure all Java classes are included in the project.
4. Run `Main.java`.
5. Select an option from the main menu.

## Menu Options

1. Search Stock
2. View Historical Data
3. Analyze Stock
4. Compare Stocks
5. View Watchlist
6. Manage Watchlist
7. Sort and Filter Historical Data
0. Exit

## Available Stock Tickers

The application supports the stock tickers included in the provided CSV files.

- AAPL
- AMZN
- AVGO
- BRK
- GOOGL
- LLY
- META
- MSFT
- NVDA
- TSLA

## Stock Analysis

The Analyze Stock option calculates:

- Highest closing price
- Lowest closing price
- Average closing price
- Percentage price change
- Average trading volume
- Best trading day
- Worst trading day

The user selects a stock and a date range to perform the analysis.

## Watchlist

The Watchlist feature allows users to:

- Add stocks to a personal watchlist.
- Remove stocks from the watchlist.
- Display all stocks currently in the watchlist.
- View the latest available closing price for each stock.
- View the percentage price change compared to the previous available trading day.

The application checks ticker symbols against the available stock data and prevents duplicate entries.

The watchlist is stored while the program is running and resets when the application is closed.

## Stock Comparison

The Compare Stocks option allows users to select at least two different stocks and compare their performance over a selected date range.

The comparison displays:

- Period return
- Average closing price
- Highest closing price
- Lowest closing price
- Average trading volume

The results are displayed in a table so users can compare the selected stocks side by side.

## Sorting and Filtering

The Sort and Filter Historical Data option allows users to select a stock, specify a date range, and organize the historical records.

Available sorting options include:

1. Date (Oldest to Newest)
2. Closing Price (Highest to Lowest)
3. Trading Volume (Highest to Lowest)

The application first filters the stock records using the selected date range and then sorts the results according to the user's selection.

## Date Format

Dates must be entered using the following format:

`YYYY-MM-DD`

Example: `2026-03-31`

The application checks date ranges to make sure the start date is not after the end date.

## Program Architecture

**Main:** Starts the Mini Market Terminal application.

**PriceRecord:** Stores the market data for one trading day, including date, opening price, closing price, high price, low price, and trading volume.

**Stock:** Represents one stock and stores its historical PriceRecord objects.

**MarketDataManager:** Loads historical stock data from CSV files and manages the available stocks.

**MarketAnalyzer:** Performs calculations on stock data, including price changes, averages, highest and lowest prices, and best and worst trading days.

**MarketAnalysisResult:** Stores the results produced by MarketAnalyzer.

**MarketTerminal:** Provides the text-based user interface and manages interaction with the user. It connects the different classes and allows users to access the application's features.

**Watchlist:** Manages the user's personal stock watchlist, including adding, removing, and displaying stocks with their latest available prices and percentage changes.

**StockComparator:** Compares multiple stocks over a selected date range using the MarketAnalyzer class and displays their results side by side.

**MarketSorter:** Organizes historical stock records by date, closing price, or trading volume.

## Screenshots

### Code Running Program, Loading Files, and Searching a Stock

<img width="377" height="705" alt="SS_1" src="https://github.com/user-attachments/assets/ed872c5a-5be5-4674-9d1c-fb1e1e1d53e7" />


### Code Running Stock Analysis

<img width="482" height="872" alt="SS_2" src="https://github.com/user-attachments/assets/32b147a7-0b92-4d00-8645-8c6bb3065b62" />


### Code Running View Historical Data

<img width="758" height="907" alt="SS_3" src="https://github.com/user-attachments/assets/40114934-7389-4d73-8a95-d67d43f1184d" />


### Code Running Watchlist

<img width="495" height="892" alt="SS_4" src="https://github.com/user-attachments/assets/e9083cc8-5742-41fe-a0e6-569b4dd05e4a" />


### Code Running Stock Comparison

<img width="547" height="838" alt="SS_5" src="https://github.com/user-attachments/assets/653208f3-5419-45aa-bede-dbd2f74e2a92" />


### Code Running Sorting and Filtering

<img width="746" height="868" alt="SS_6" src="https://github.com/user-attachments/assets/9f338e73-777a-496c-b9c6-3d5c0ed3622e" />


