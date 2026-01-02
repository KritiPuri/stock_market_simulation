/**
 * TradingService.java
 * Handles stock trading operations (buy/sell).
 * Follows SRP - single responsibility for trading.
 * Follows DIP - depends on abstractions (repositories).
 */
public class TradingService implements ITradingService {
    private final IUserRepository userRepository;
    private final IStockRepository stockRepository;

    public TradingService(IUserRepository userRepository, IStockRepository stockRepository) {
        this.userRepository = userRepository;
        this.stockRepository = stockRepository;
    }

    @Override
    public boolean buyStock(String username, String symbol, int quantity) {
        User user = userRepository.getUser(username);
        Stock stock = stockRepository.getStock(symbol);

        if (user == null) {
            System.out.println("User not found.");
            return false;
        }

        if (stock == null) {
            System.out.println("Stock not found.");
            return false;
        }

        double totalCost = stock.getPrice() * quantity;

        if (user.getCashBalance() < totalCost) {
            System.out.println("Insufficient funds.");
            return false;
        }

        user.deductCash(totalCost);
        user.addToPortfolio(symbol, quantity);
        user.addTransaction(new Transaction(symbol, quantity, stock.getPrice()));
        
        System.out.println("Purchase successful.");
        return true;
    }

    @Override
    public boolean sellStock(String username, String symbol, int quantity) {
        User user = userRepository.getUser(username);
        Stock stock = stockRepository.getStock(symbol);

        if (user == null) {
            System.out.println("User not found.");
            return false;
        }

        if (stock == null) {
            System.out.println("Stock not found.");
            return false;
        }

        if (user.getStockQuantity(symbol) < quantity) {
            System.out.println("Not enough shares.");
            return false;
        }

        double totalValue = stock.getPrice() * quantity;
        user.addCash(totalValue);
        user.removeFromPortfolio(symbol, quantity);
        user.addTransaction(new Transaction(symbol, -quantity, stock.getPrice()));
        
        System.out.println("Sale successful.");
        return true;
    }
}
