package Lesson10.Final;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        userService.initializeUsers();

        while (true) {
            System.out.println("1. Login\n2. Register\n0. Quit");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.println("Please enter the credentials.");
                    System.out.print("username: ");
                    String username = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    User user = userService.login(username, password);
                    if (user != null) {
                        System.out.println("Login Successful!");
                        if () {

                        }
                    }


                }
                case "2" -> {
                    // TODO: read username and password, call userService.register(...)
                    // print a success message if it returns true
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}