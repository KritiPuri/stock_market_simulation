/**
 * AuthenticationService.java
 * Handles user authentication and registration.
 * Follows SRP - single responsibility for authentication.
 * Follows DIP - depends on IUserRepository abstraction.
 */
public class AuthenticationService implements IAuthenticationService {
    private final IUserRepository userRepository;

    public AuthenticationService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean register(String username, String password, double initialBalance) {
        User newUser = new User(username, password, initialBalance);
        boolean success = userRepository.addUser(newUser);
        
        if (success) {
            System.out.println("Registration successful.");
        } else {
            System.out.println("Error: Username already exists.");
        }
        
        return success;
    }

    @Override
    public boolean authenticate(String username, String password) {
        User user = userRepository.getUser(username);
        
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful.");
            return true;
        }
        
        System.out.println("Login failed. Invalid username or password.");
        return false;
    }
}
