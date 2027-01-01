package Lesson10.Final;

import java.util.Scanner;

public class StudentMenu {
    private final Scanner scanner;
    private final QuestionService questionService;

    public StudentMenu(Scanner scanner, QuestionService questionService) {
        this.scanner = scanner;
        this.questionService = questionService;
    }

    public void open() {
        while (true) {
            System.out.println("1. Start\n2. Exit");
            switch (scanner.nextLine().trim()) {
                case "1" -> System.out.println("Quiz not implemented yet");
                case "2" -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
