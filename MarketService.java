import java.util.Collection;
import java.util.Random;

/**
 * MarketService.java
 * Handles market-related operations (price simulation, stock display).
 * Follows SRP - single responsibility for market operations.
 * Follows DIP - depends on IStockRepository abstraction.
 */
public class MarketService implements IMarketService {
    private final IStockRepository stockRepository;
    private final Random random;

    public MarketService(IStockRepository stockRepository) {
        this.stockRepository = stockRepository;
        this.random = new Random();
    }

    @Override
    public void simulatePriceChanges() {
        Collection<Stock> stocks = stockRepository.getAllStocks();
        
        for (Stock stock : stocks) {
            // Simulate 10% up or down
            double changePercent = -0.1 + (0.2 * random.nextDouble());
            double change = stock.getPrice() * changePercent;
            double newPrice = stock.getPrice() + change;
            stockRepository.updateStockPrice(stock.getSymbol(), newPrice);
        }
        
        System.out.println("Price changes simulated.");
    }

    @Override
    public void displayAllStocks() {
        System.out.println("Available Stocks:");
        Collection<Stock> stocks = stockRepository.getAllStocks();
        
        for (Stock stock : stocks) {
            System.out.println(stock);
        }
    }

    @Override
    public void showStockPrice(String symbol) {
        Stock stock = stockRepository.getStock(symbol);
        
        if (stock == null) {
            System.out.println("Stock not found.");
            return;
        }

        System.out.printf("Current price of %s (%s): $%.2f%n", 
            stock.getCompanyName(), symbol, stock.getPrice());
    }
}
