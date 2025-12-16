package logic;

import domain.users.User;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class UserManager implements Serializable {
    private static UserManager instance;
    private Set<User> users; // uniqueness

    public static UserManager getInstance() {
        if (UserManager.instance == null) {
            UserManager.instance = new UserManager();
        }

        return UserManager.instance;
    }

    public static void setInstance(UserManager userManager) {
        UserManager.instance = userManager;
    }

    private UserManager() {
        this.users = new HashSet<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public User getUserByEmail(String email) {
        for(User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }

        return null;
    }

}
