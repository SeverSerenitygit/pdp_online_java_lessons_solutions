package Lesson10.Final.menu;

import Lesson10.Final.model.Answer;
import Lesson10.Final.service.QuestionService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class TeacherMenu {
    private final Scanner scanner;
    private final QuestionService questionService;

    public TeacherMenu(Scanner scanner, QuestionService questionService) {
        this.scanner = scanner;
        this.questionService = questionService;
    }

    /**
     * Opening menu for Student with five options
     */
    public void open() {
        while (true) {
            System.out.println("1. Create\n2. Delete\n3. Update\n4. List\n5. Exit");
            switch (scanner.nextLine().trim()) {
                case "1" -> createQuestion();
                case "2" -> deleteQuestion();
                case "3" -> updateQuestion();
                case "4" -> listQuestions();
                case "5" -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    /**
     * calls questionService class's create method to create question
     */
    private void createQuestion() {
        String text = readLine("Question text: ");
        if (questionService.create(text, readAnswers())) {
            System.out.println("Question created");
        }
    }

    /**
     * calls questionService class's delete method to delete question
     */
    private void deleteQuestion() {
        if (questionService.delete(readIndex())) {
            System.out.println("Question deleted");
        }
    }

    /**
     * calls questionService class's update method to update question
     * performs additional checks to see if valid question
     */
    private void updateQuestion() {
        int index = readIndex();

        if (index < 0 || index >= questionService.getQuestions().length) {
            System.out.println("Question not found");
            return;
        }

        String text = readLine("New question text: ");
        if (questionService.update(index, text, readAnswers())) {
            System.out.println("Question updated");
        }
    }

    /**
     * lists questions with indexes
     */
    private void listQuestions() {
        AtomicInteger number = new AtomicInteger(1);
        Arrays.stream(questionService.getQuestions()).forEach(question -> {
            System.out.print(number.getAndIncrement() + ") ");
            question.show();
        });
    }

    /**
     * reads answers from user to create a question
     * @return returns List of answers provided by the user
     */
    private List<Answer> readAnswers() {
        List<Answer> answers = new ArrayList<>();
        while (answers.size() < 4) {
            String text = readLine("Answer (empty line to finish): ");
            if (text.isEmpty()) {
                break;
            }
            boolean correct = readLine("Is it correct? (y/n): ").equalsIgnoreCase("y");
            answers.add(new Answer(text, correct));
        }
        return answers;
    }

    /** Converts the number typed by the user to an array index, or -1 if it is not a number. */
    private int readIndex() {
        try {
            return Integer.parseInt(readLine("Question number: ")) - 1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * prompts a message and asks for user input
     * @param prompt message to be prompted
     * @return string inputted by the user
     */
    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}