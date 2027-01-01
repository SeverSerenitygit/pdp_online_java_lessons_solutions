package Lesson10.Final;

import java.sql.SQLOutput;

public class UserService {
    private static final int MAX_USERS = 10;
    // [i][0] -> username, [i][1] -> password, [i][2] -> Role
    String[][] listOfUsers = new String[10][3];
    private int userCount = 0;

    public void initializeUsers() {
        User user1 = new User("john", "+183428923", "JohnnyIsSmart!", Role.STUDENT);
        User user2 = new User("mark", "+793201832", "IgnoringLessons", Role.STUDENT);
        User user3 = new User("bob", "+52228000", "NotStrongEnough?", Role.STUDENT);
        User teacher1 = new User("david", "+9987620013", "IDon'tLikeHomeWorks", Role.TEACHER);
        User teacher2 = new User("Lee", "+9979321043", "KnockTheDoor!", Role.TEACHER);
        User[] users = {user1, user2, user3, teacher1, teacher2 };
        for (int i = 0; i < users.length; i++) {
            listOfUsers[i][0] = users[i].getUsername();
            listOfUsers[i][1] = users[i].getPassword();
            listOfUsers[i][2] = users[i].getRole().name();
        }

        userCount = users.length;
    }

    public boolean usernameExist(String givenUsername) {
        for (int i = 0; i < userCount; i++) {
            if (listOfUsers[i][0].equals(givenUsername)) {
                return true;
            }
        }

        return false;
    }

    public int findUser(String givenUsername) {
        for (int i = 0; i < userCount; i++) {
            if (listOfUsers[i][0].equals(givenUsername)) {
                return i;
            }
        }

        return -1;
    }

    public boolean register(String givenUsername, String givenPassword) {
        if (usernameExist(givenUsername)) {
            System.out.println("User already exist!");
            return false;
        }

        if (userCount >= 10) {
            System.out.println("Maximum number of users have already been reached! (10)");
            return false;
        }

        listOfUsers[userCount][0] = givenUsername;
        listOfUsers[userCount][1] = givenPassword;
        listOfUsers[userCount][2] = Role.STUDENT.name();

        userCount++;

        return true;
    }

    public User login(String loginUsername, String loginPassword) {
        int tempResult = findUser(loginUsername);
        if (tempResult == -1) {
            System.out.println("User not found!");
            return null;
        }

        if (listOfUsers[tempResult][1].equals(loginPassword)) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Password incorrect!");
            return false;
        }
    }
}
