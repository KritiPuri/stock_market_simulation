import java.util.Map;

/**
 * PortfolioService.java
 * Handles portfolio and transaction history operations.
 * Follows SRP - single responsibility for portfolio management.
 * Follows DIP - depends on abstractions.
 */
public class PortfolioService implements IPortfolioService {
    private final IUserRepository userRepository;
    private final IStockRepository stockRepository;

    public PortfolioService(IUserRepository userRepository, IStockRepository stockRepository) {
        this.userRepository = userRepository;
        this.stockRepository = stockRepository;
    }

    @Override
    public void displayPortfolio(String username) {
        User user = userRepository.getUser(username);
        
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Portfolio for " + username + ":");
        Map<String, Integer> portfolio = user.getPortfolio();
        
        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            String symbol = entry.getKey();
            int quantity = entry.getValue();
            Stock stock = stockRepository.getStock(symbol);
            
            if (stock != null) {
                double currentValue = stock.getPrice() * quantity;
                System.out.printf("%s - Quantity: %d, Current Value: $%.2f%n", 
                    symbol, quantity, currentValue);
            }
        }
        
        System.out.printf("Cash Balance: $%.2f%n", user.getCashBalance());
    }

    @Override
    public void displayTransactionHistory(String username) {
        User user = userRepository.getUser(username);
        
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Transaction history for " + username + ":");
        
        for (Transaction transaction : user.getTransactionHistory()) {
            System.out.println(transaction);
        }
    }

    @Override
    public double calculateProfitLoss(String username) {
        User user = userRepository.getUser(username);
        
        if (user == null) {
            System.out.println("User not found.");
            return 0.0;
        }

        double totalProfitLoss = 0.0;

        for (Transaction transaction : user.getTransactionHistory()) {
            Stock stock = stockRepository.getStock(transaction.getSymbol());
            
            if (stock != null) {
                double currentValue = stock.getPrice() * transaction.getQuantity();
                double costBasis = transaction.getPrice() * transaction.getQuantity();
                totalProfitLoss += currentValue - costBasis;
            }
        }

        System.out.printf("Total Profit/Loss for %s: $%.2f%n", username, totalProfitLoss);
        return totalProfitLoss;
    }
}
