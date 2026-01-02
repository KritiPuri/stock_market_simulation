/**
 * IMarketService.java
 * Interface for market operations.
 * Follows ISP - segregated interface for market simulation.
 */
public interface IMarketService {
    void simulatePriceChanges();
    void displayAllStocks();
    void showStockPrice(String symbol);
}
