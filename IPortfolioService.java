/**
 * IPortfolioService.java
 * Interface for portfolio operations.
 * Follows ISP - segregated interface for portfolio management.
 */
public interface IPortfolioService {
    void displayPortfolio(String username);
    void displayTransactionHistory(String username);
    double calculateProfitLoss(String username);
}
