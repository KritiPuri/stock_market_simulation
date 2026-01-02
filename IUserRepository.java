/**
 * IUserRepository.java
 * Interface for user repository operations.
 * Follows DIP (Dependency Inversion Principle) and ISP (Interface Segregation Principle).
 */
public interface IUserRepository {
    boolean addUser(User user);
    User getUser(String username);
    boolean userExists(String username);
}
