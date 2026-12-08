
package service;

import java.util.ArrayList;
import model.User;
import util.Validator;

public class UserService {
    private final ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (!Validator.isNonBlank(user.getUsername())) {
            throw new IllegalArgumentException("Username cannot be blank");
        }
        if (findByUsername(user.getUsername()) != null) {
            throw new IllegalArgumentException("Username already exists");
        }

        users.add(user);
    }

    public User findByUsername(String username) {
        if (!Validator.isNonBlank(username)) {
            return null;
        }

        String searchName = username.trim();
        for (User user : users) {
            if (user.getUsername() != null
                    && user.getUsername().equalsIgnoreCase(searchName)) {
                return user;
            }
        }
        return null;
    }

    public ArrayList<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}
