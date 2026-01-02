import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * User.java
 * Represents a user in the stock market simulator.
 * Follows SRP - handles only user data and portfolio management.
 */
public class User {
    private final String username;
    private final String password;
    private double cashBalance;
    private final Map<String, Integer> portfolio;
    private final List<Transaction> transactionHistory;

    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.password = password;
        this.cashBalance = initialBalance;
        this.portfolio = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(double cashBalance) {
        this.cashBalance = cashBalance;
    }

    public void addCash(double amount) {
        this.cashBalance += amount;
    }

    public void deductCash(double amount) {
        this.cashBalance -= amount;
    }

    public Map<String, Integer> getPortfolio() {
        return portfolio;
    }

    public void addToPortfolio(String symbol, int quantity) {
        portfolio.put(symbol, portfolio.getOrDefault(symbol, 0) + quantity);
    }

    public void removeFromPortfolio(String symbol, int quantity) {
        int currentQuantity = portfolio.getOrDefault(symbol, 0);
        portfolio.put(symbol, currentQuantity - quantity);
        if (portfolio.get(symbol) <= 0) {
            portfolio.remove(symbol);
        }
    }

    public int getStockQuantity(String symbol) {
        return portfolio.getOrDefault(symbol, 0);
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }
}
