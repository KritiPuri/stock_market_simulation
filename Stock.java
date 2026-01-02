/**
 * Stock.java
 * Represents a stock entity in the stock market simulator.
 * Follows SRP (Single Responsibility Principle) - handles only stock data.
 */
public class Stock {
    private final String symbol;
    private final String companyName;
    private double price;

    public Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Symbol: %s, Company: %s, Price: $%.2f", symbol, companyName, price);
    }
}
