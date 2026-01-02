/**
 * AccountService.java
 * Handles account balance operations.
 * Follows SRP - single responsibility for account management.
 * Follows DIP - depends on IUserRepository abstraction.
 */
public class AccountService implements IAccountService {
    private final IUserRepository userRepository;

    public AccountService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void addCashBalance(String username, double amount) {
        User user = userRepository.getUser(username);
        
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        user.addCash(amount);
        System.out.printf("Cash balance updated. New balance: $%.2f%n", user.getCashBalance());
    }

    @Override
    public double checkCashBalance(String username) {
        User user = userRepository.getUser(username);
        
        if (user == null) {
            System.out.println("User not found.");
            return 0.0;
        }

        System.out.printf("Cash balance for %s: $%.2f%n", username, user.getCashBalance());
        return user.getCashBalance();
    }
}
