import java.util.HashMap;
import java.util.Map;

/**
 * UserRepository.java
 * Concrete implementation of IUserRepository.
 * Follows OCP (Open/Closed Principle) - open for extension, closed for modification.
 */
public class UserRepository implements IUserRepository {
    private final Map<String, User> users;

    public UserRepository() {
        this.users = new HashMap<>();
    }

    @Override
    public boolean addUser(User user) {
        if (userExists(user.getUsername())) {
            return false;
        }
        users.put(user.getUsername(), user);
        return true;
    }

    @Override
    public User getUser(String username) {
        return users.get(username);
    }

    @Override
    public boolean userExists(String username) {
        return users.containsKey(username);
    }
}
