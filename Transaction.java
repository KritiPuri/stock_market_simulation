import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction.java
 * Represents a transaction record in the stock market simulator.
 * Follows SRP - handles only transaction data.
 */
public class Transaction {
    private final String symbol;
    private final int quantity;
    private final double price;
    private final LocalDateTime timestamp;

    public Transaction(String symbol, int quantity, double price) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = LocalDateTime.now();
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Symbol: %s, Quantity: %d, Price: $%.2f, Time: %s",
                symbol, quantity, price, timestamp.format(formatter));
    }
}
