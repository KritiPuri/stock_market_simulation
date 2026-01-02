import java.util.Collection;

/**
 * IStockRepository.java
 * Interface for stock repository operations.
 * Follows DIP and ISP.
 */
public interface IStockRepository {
    void addStock(Stock stock);
    Stock getStock(String symbol);
    boolean stockExists(String symbol);
    Collection<Stock> getAllStocks();
    void updateStockPrice(String symbol, double newPrice);
}
