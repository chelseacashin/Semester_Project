# Mini Market Terminal — Milestone 3

This project builds on the previous **Mini Market Terminal** milestone by adding an AI-generated comparison of selected stocks. The program uses historical stock data stored in CSV files, calculates statistics with `MarketAnalyzer`, and sends those calculated statistics to the OpenAI API for a written comparison.

The AI feature is intended to explain and compare the supplied historical information. It does not fetch live stock prices, predict future prices, or provide investment recommendations.

## Features

The terminal includes the existing Milestone 2 features, along with the new AI Stock Comparison option:

- Search for a stock.
- View historical stock data.
- Analyze a stock's historical performance.
- Compare multiple stocks using calculated statistics.
- View and manage a watchlist.
- Sort and filter historical data.
- **AI Stock Comparison:** select at least two stocks and a date range to receive an AI-generated comparison based on the available historical data.

## Milestone 2 Screenshots

<!-- Paste the screenshots and descriptions from your previous README in this section. -->



## Milestone 3 Screenshots

<!-- Add your new Milestone 3 screenshots below this heading. -->

### 1. Updated Main Menu

<!-- Insert screenshot of the menu showing the AI Stock Comparison option here. -->


### 2. Selecting Stocks and a Date Range

<!-- Insert screenshot showing the selected ticker symbols and date range here. -->


### 3. AI-Generated Stock Comparison

<!-- Insert screenshot showing the AI comparison output here. -->


## Opening the Project in IntelliJ IDEA

1. Download or clone the project from GitHub.
2. If you downloaded a ZIP, extract it first.
3. Open IntelliJ IDEA and select **File → Open**.
4. Choose the project folder containing `pom.xml`.
5. Allow IntelliJ IDEA to load the Maven project and download its dependencies.
6. Make sure the project is using **Java 17 or newer** under **File → Project Structure → Project**.
7. Configure the `OPENAI_API_KEY` environment variable in **Run → Edit Configurations** for the `Main` run configuration.
8. Run `Main.java`.

## Using the AI Stock Comparison

1. Start the program by running `Main.java`.
2. Select **8. AI Stock Comparison** from the main menu.
3. Enter at least two ticker symbols separated by commas, such as `AAPL, MSFT`.
4. Enter the start and end dates when prompted.
5. The program gathers the available historical records, calculates comparison statistics, and sends those statistics to the OpenAI API.
6. The AI-generated comparison is displayed in the terminal.

At least two selected stocks must have historical data available for the chosen date range.

## Sample Data

The `data` folder includes small, fictional sample CSV files for `AAPL` and `MSFT`. They are included to help test the program and are **not actual historical market data**.

For a quick test, select option 8 and use:

- Tickers: `AAPL, MSFT`
- Start date: `2025-01-02`
- End date: `2025-01-08`

## CSV File Format

To use other stock data, place the CSV files in the `data` folder. The filename must begin with the stock ticker, for example `NVDA.csv` or `NVDA_history.csv`.

The first row must contain the column headings. Data rows should follow this order:

```csv
Date,Open,High,Low,Close,Volume
```

Use dates in `YYYY-MM-DD` format. The program currently reads one stock per CSV file.

## OpenAI API Setup

The AI comparison uses the OpenAI Java SDK. The `pom.xml` file lists the SDK as a Maven dependency so IntelliJ/Maven can download the library required by `AIStockComparator.java`.

The program reads the API key from the `OPENAI_API_KEY` environment variable using `OpenAIOkHttpClient.fromEnv()`.

In IntelliJ IDEA:

1. Open **Run → Edit Configurations**.
2. Select the configuration used to run `Main`.
3. Find **Environment variables** and open its editor.
4. Add `OPENAI_API_KEY` as the variable name and your own API key as its value.
5. Apply the changes and run the program.

API keys must remain private. **Do not put a real API key in Java source code, commit it to GitHub, or include it in screenshots.** Anyone who wants to use the AI feature must configure their own API key. If a key is accidentally exposed, revoke it and create a new one.

API usage is separate from a ChatGPT subscription and may incur charges. Check the API account's access and billing arrangements before making requests.

## Maven Configuration

The `pom.xml` file is the Maven project configuration. It identifies the project and lists external Java libraries it needs, including the OpenAI Java SDK. Maven uses this file to download and manage those dependencies, so the project can compile without manually adding the SDK JAR files.

## Notes

- The AI comparison uses statistics calculated from the historical records available in the selected date range.
- The quality of the comparison depends on the completeness and accuracy of the CSV data.
- The included sample data is fictional and should only be used for testing the program.
- The AI output is an educational summary of historical data, not a prediction or investment recommendation.
