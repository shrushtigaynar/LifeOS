
package service;

import model.User;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import exception.InvalidUserException;
import storage.DataStorage;

public class UserService {

    private List<User> userList = new ArrayList<>();

    private static final String FILE_NAME = "users.dat";

    // Constructor: Load users when service is created
    @SuppressWarnings("unchecked")
    public UserService() {
        List<User> savedUsers =
            (List<User>) DataStorage.loadData(FILE_NAME);

        if (savedUsers != null) {
            userList = savedUsers;
        }
    }

    // 1. Create User
    public User createUser(int id, String name, String email) {

        for (User user : userList) {
            if (user.getId() == id) {
                throw new InvalidUserException(
                    "User with ID " + id + " already exists"
                );
            }
        }

        User user = new User(id, name, email);
        userList.add(user);

        DataStorage.saveData(userList, FILE_NAME);

        return user;
    }

    // 2. Find User By ID
    public User findUserById(int id) {

        for (User user : userList) {
            if (user.getId() == id) {
                return user;
            }
        }

        throw new InvalidUserException(
            "User with ID " + id + " does not exist"
        );
    }

    // 3. Update User
    public User updateUser(int id, String name, String email) {

        for (User user : userList) {
            if (user.getId() == id) {

                user.setName(name);
                user.setEmail(email);

                DataStorage.saveData(userList, FILE_NAME);

                return user;
            }
        }

        throw new InvalidUserException(
            "Cannot update. User with ID " + id + " does not exist"
        );
    }

    // 4. Delete User
    public boolean deleteUser(int id) {

        Iterator<User> iterator = userList.iterator();

        while (iterator.hasNext()) {
            User user = iterator.next();

            if (user.getId() == id) {
                iterator.remove();

                DataStorage.saveData(userList, FILE_NAME);

                return true;
            }
        }

        return false;
    }

    // 5. Get All Users
    public List<User> getAllUsers() {
        return new ArrayList<>(userList);
    }
}
