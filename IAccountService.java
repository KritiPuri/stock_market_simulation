/**
 * IAccountService.java
 * Interface for account operations.
 * Follows ISP - segregated interface for account management.
 */
public interface IAccountService {
    void addCashBalance(String username, double amount);
    double checkCashBalance(String username);
}
