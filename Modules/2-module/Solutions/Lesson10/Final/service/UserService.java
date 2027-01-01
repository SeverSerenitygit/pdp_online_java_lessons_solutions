package Lesson10.Final.service;

import Lesson10.Final.model.Role;
import Lesson10.Final.model.User;

public class UserService {
    private static final int MAX_USERS = 10;
    private final User[] users = new User[MAX_USERS];
    private int userCount = 0;

    public void initializeUsers() {
        users[0] = new User("john", "JohnnyIsSmart!", Role.STUDENT);
        users[1] = new User("mark", "IgnoringLessons", Role.STUDENT);
        users[2] = new User("bob", "NotStrongEnough?", Role.STUDENT);
        users[3] = new User("david", "IDon'tLikeHomeWorks", Role.TEACHER);
        users[4] = new User("Lee", "KnockTheDoor!", Role.TEACHER);
        userCount = 5;
    }

    private User findUser(String username) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equals(username)) {
                return users[i];
            }
        }
        return null;
    }

    public boolean register(String username, String password) {
        if (findUser(username) != null) {
            System.out.println("User already exist");
            return false;
        }
        if (userCount >= MAX_USERS) {
            System.out.println("Maximum number of users reached: " + MAX_USERS);
            return false;
        }
        users[userCount++] = new User(username, password, Role.STUDENT);
        return true;
    }

    public User login(String username, String password) {
        User user = findUser(username);
        if (user == null) {
            System.out.println("User not found");
            return null;
        } else if (!user.getPassword().equals(password)) {
            System.out.println("Password Incorrect!");
            return null;
        }

        return user;
    }
}