/**
 * ITradingService.java
 * Interface for trading operations.
 * Follows ISP - segregated interface for trading only.
 */
public interface ITradingService {
    boolean buyStock(String username, String symbol, int quantity);
    boolean sellStock(String username, String symbol, int quantity);
}
