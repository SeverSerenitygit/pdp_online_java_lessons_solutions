package Lesson10.Final;

import Lesson10.Final.menu.StudentMenu;
import Lesson10.Final.menu.TeacherMenu;
import Lesson10.Final.model.Role;
import Lesson10.Final.model.User;
import Lesson10.Final.service.QuestionService;
import Lesson10.Final.service.UserService;

import java.util.Scanner;

/**
 * handles login, register and exit and direct them into correct methods
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        userService.initializeUsers();

        QuestionService questionService = new QuestionService();
        StudentMenu studentMenu = new StudentMenu(scanner, questionService);
        TeacherMenu teacherMenu = new TeacherMenu(scanner, questionService);

        while (true) {
            System.out.println("1. Login\n2. Register\n0. Quit");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Username: ");
                    String username = scanner.nextLine().trim();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    User user = userService.login(username, password);
                    if (user != null) {
                        System.out.println("Login successful!");
                        if (user.getRole() == Role.TEACHER) {
                            teacherMenu.open();
                        } else {
                            studentMenu.open();
                        }
                    }
                }
                case "2" -> {
                    System.out.print("Username: ");
                    String username = scanner.nextLine().trim();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    if (username.isEmpty() || password.isBlank()) {
                        System.out.println("Username and password cannot be empty");
                    } else if (userService.register(username, password)) {
                        System.out.println("Registration successful!");
                    }
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}