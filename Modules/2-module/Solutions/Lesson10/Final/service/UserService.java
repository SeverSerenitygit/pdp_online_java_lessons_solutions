package Lesson10.Final.service;

import Lesson10.Final.model.*;

/**
 * Manages user accounts: registration and login.
 * Users are kept in memory and are lost when the program ends.
 */
public class UserService {
    /** Maximum number of users that can be stored. */
    private static final int MAX_USERS = 10;

    /** Registered users; only the first {@code userCount} slots are filled. */
    private final User[] users = new User[MAX_USERS];

    /** Number of registered users. */
    private int userCount = 0;

    /** Creates a service with no users. */
    public UserService() {
    }

    /**
     * Adds the five starting users. Call this once, before any
     * registration, because it overwrites the first five slots.
     */
    public void initializeUsers() {
        users[0] = new User("john", "JohnnyIsSmart!", Role.STUDENT);
        users[1] = new User("mark", "IgnoringLessons", Role.STUDENT);
        users[2] = new User("bob", "NotStrongEnough?", Role.STUDENT);
        users[3] = new User("david", "IDon'tLikeHomeWorks", Role.TEACHER);
        users[4] = new User("Lee", "KnockTheDoor!", Role.TEACHER);
        userCount = 5;
    }

    /**
     * Finds a user by username (case-sensitive).
     *
     * @param username the username to search for
     * @return the matching user, or {@code null} if there is none
     */
    private User findUser(String username) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equals(username)) {
                return users[i];
            }
        }
        return null;
    }

    /**
     * Registers a new user with the {@link Role#STUDENT} role.
     * Prints the reason if registration fails.
     *
     * @param username the username, which must not be taken
     * @param password the user's password
     * @return {@code true} if registered, {@code false} if the username
     *         is taken or the user limit is reached
     */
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

    /**
     * Checks the credentials of a user.
     * Prints the reason if login fails.
     *
     * @param username the username
     * @param password the password
     * @return the logged-in user, or {@code null} if the username is
     *         unknown or the password is wrong
     */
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