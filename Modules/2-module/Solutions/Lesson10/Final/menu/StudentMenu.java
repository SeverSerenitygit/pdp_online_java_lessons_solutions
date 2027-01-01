package Lesson10.Final.menu;

import Lesson10.Final.model.Question;
import Lesson10.Final.service.QuestionService;

import java.util.Scanner;

public class StudentMenu {
    private final Scanner scanner;
    private final QuestionService questionService;

    public StudentMenu(Scanner scanner, QuestionService questionService) {
        this.scanner = scanner;
        this.questionService = questionService;
    }

    /**
     * Opening menu for Student with two possible options:
     * 1. start quiz
     * 2. Exit
     */
    public void open() {
        while (true) {
            System.out.println("1. Start\n2. Exit");
            switch (scanner.nextLine().trim()) {
                case "1" -> startQuiz();
                case "2" -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    /**
     * method to start the quiz, asks all the questions, gets answers and prints the results at the end of the test
     */
    private void startQuiz() {
        Question[] questions = questionService.getQuestions();
        String[][] userResult = new String[10][3];

        if (questions.length == 0) {
            System.out.println("There are no questions yet");
            return;
        }

        for (int i = 0; i < questions.length; i++) {
            questions[i].show();
            int choice = readChoice(questions[i].getListOfAnswer().size());
            boolean correct = choice == questions[i].getCorrectAnswerIndex() + 1;

            userResult[i][0] = questions[i].getQuestion();
            userResult[i][1] = String.valueOf(choice);
            userResult[i][2] = String.valueOf(correct);
        }

        for (int i = 0; i < questions.length; i++) {
            System.out.println(userResult[i][0] + " -> " + userResult[i][1] + " => " + userResult[i][2]);
        }
    }

    /**
     * helper method for startQuiz(), reads choice for question from the user and returns it
     * @param max specifies the maximum number of answers available to specific question
     *            (will happen automatically) don't interfere
     * @return returns the choice the user has made
     */
    private int readChoice(int max) {
        while (true) {
            System.out.print("Your choice (number): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // not a number: fall through to the message below
            }
            System.out.println("Enter a number from 1 to " + max);
        }
    }
}
