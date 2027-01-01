package Lesson10.Final;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class TeacherMenu {
    private final Scanner scanner;
    private final QuestionService questionService;

    public TeacherMenu(Scanner scanner, QuestionService questionService) {
        this.scanner = scanner;
        this.questionService = questionService;
    }

    public void open() {
        while (true) {
            System.out.println("1. Delete\n2. Create\n3.Update\n4.Exit");
            switch (scanner.nextLine().trim()) {
                case "1" -> {
                    System.out.println("Please enter a index of the question to delete");
                    int index = scanner.nextInt();
                    boolean isDeleted = questionService.delete(index);
                    if (isDeleted) {
                        System.out.println("The question is successfully deleted!");
                    } else {
                        System.out.println("could not find question in index you provided!");
                    }
                }
                case "2" -> {
                    System.out.println("Please enter text for the question you want to create");
                    String question = scanner.nextLine();
                    List<Answer> givenAnswers = new ArrayList<>();
                    boolean isDone = false;
                    while (isDone) {
                        System.out.print("enter a answer for your question: ");
                        String answer = scanner.nextLine();
                        System.out.println("Please specify whatever it is correct answer of not (case-sensitive)");
                        boolean isCorrectAnswer = false;
                        try {
                            isCorrectAnswer = scanner.nextBoolean();
                        } catch (InputMismatchException e) {
                            System.out.println("enter a valid boolean type: true or false!");
                            return;
                        }

                        Answer temp = new Answer(answer, isCorrectAnswer);
                        givenAnswers.add(temp);
                        System.out.println("answer is added to your question successfully!");
                        if (givenAnswers.size() >= 4) {
                            isDone = true;
                        }
                    }
                }
                case "3" -> {
                    System.out.print("enter a index for question you want to update: ");
                    int index = scanner.nextInt();
                    System.out.println("Please enter text for the question you want to update");
                    String question = scanner.nextLine();
                    List<Answer> givenAnswers = new ArrayList<>();
                    boolean isDone = false;
                    while (isDone) {
                        System.out.print("enter a answer for your question: ");
                        String answer = scanner.nextLine();
                        System.out.println("Please specify whatever it is correct answer of not (case-sensitive)");
                        boolean isCorrectAnswer = false;
                        try {
                            isCorrectAnswer = scanner.nextBoolean();
                        } catch (InputMismatchException e) {
                            System.out.println("enter a valid boolean type: true or false!");
                            return;
                        }

                        Answer temp = new Answer(answer, isCorrectAnswer);
                        givenAnswers.add(temp);
                        System.out.println("answer is added to your question successfully!");
                        if (givenAnswers.size() >= 4) {
                            isDone = true;
                        }
                    }

                    boolean isUpdated = questionService.update(index, question, givenAnswers);
                    if (isUpdated) {
                        System.out.println("Your question is successfully updated!");
                    } else {
                        System.out.println("updating your question failed");
                    }
                }
                case "4" -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
