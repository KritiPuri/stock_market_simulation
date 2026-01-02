/**
 * IAuthenticationService.java
 * Interface for authentication operations.
 * Follows ISP - segregated interface for authentication only.
 */
public interface IAuthenticationService {
    boolean register(String username, String password, double initialBalance);
    boolean authenticate(String username, String password);
}
