package Lesson10.Final.service;

import Lesson10.Final.model.*;

import java.util.Arrays;
import java.util.List;

/**
 * Manages the quiz questions: creating, updating, deleting and reading them.
 * Questions are kept in memory and are lost when the program ends.
 */
public class QuestionService {
    /** Maximum number of questions that can be stored. */
    private static final int MAX_QUESTIONS = 10;

    /** Stored questions; only the first {@code questionCount} slots are filled. */
    private final Question[] questions = new Question[MAX_QUESTIONS];

    /** Number of stored questions. */
    private int questionCount = 0;

    /** Creates a service containing two sample questions. */
    public QuestionService() {
        create("2 + 2 = ?", List.of(
                new Answer("3", false), new Answer("5", false),
                new Answer("4", true), new Answer("9", false)));
        create("Which keyword creates an object in Java?", List.of(
                new Answer("new", true), new Answer("class", false)));
    }

    /**
     * Adds a new question. Prints the reason if it can't be added.
     *
     * @param text    the question text, which must not be blank
     * @param answers 2 to 4 different answers, exactly one of them correct
     * @return {@code true} if added, {@code false} if the input is invalid
     *         or the question limit is reached
     */
    public boolean create(String text, List<Answer> answers) {
        if (questionCount >= MAX_QUESTIONS) {
            System.out.println("Maximum number of questions reached: " + MAX_QUESTIONS);
            return false;
        }
        if (!isValid(text, answers)) {
            return false;
        }
        questions[questionCount++] = new Question(text, answers);
        return true;
    }

    /**
     * Replaces the text and answers of a question. The question keeps its ID.
     *
     * @param index   zero-based position of the question
     * @param text    the new text, which must not be blank
     * @param answers 2 to 4 different answers, exactly one of them correct
     * @return {@code true} if updated, {@code false} if the index or input is invalid
     */
    public boolean update(int index, String text, List<Answer> answers) {
        if (!exists(index) || !isValid(text, answers)) {
            return false;
        }
        Question question = questions[index];
        question.setQuestion(text);
        while (!question.getListOfAnswer().isEmpty()) {
            question.delete(0);
        }
        question.addAll(answers);
        return true;
    }

    /**
     * Deletes a question and shifts the later ones left.
     *
     * @param index zero-based position of the question
     * @return {@code true} if deleted, {@code false} if the index is invalid
     */
    public boolean delete(int index) {
        if (!exists(index)) {
            return false;
        }
        for (int i = index; i < questionCount - 1; i++) {
            questions[i] = questions[i + 1];
        }
        questions[--questionCount] = null;
        return true;
    }

    /**
     * Returns the stored questions in a new array. Changing the array does not
     * affect the service, but the {@link Question} objects are shared.
     *
     * @return an array with no {@code null} elements, empty if there are no questions
     */
    public Question[] getQuestions() {
        return Arrays.copyOf(questions, questionCount);
    }

    /**
     * Checks an index, printing a message if there is no question there.
     *
     * @param index zero-based position to check
     * @return {@code true} if a question exists at the index
     */
    private boolean exists(int index) {
        if (index < 0 || index >= questionCount) {
            System.out.println("Question not found");
            return false;
        }
        return true;
    }

    /**
     * Validates question data, printing the first problem found.
     *
     * @param text    the question text
     * @param answers the possible answers
     * @return {@code true} if the data is valid
     */
    private boolean isValid(String text, List<Answer> answers) {
        if (text.isBlank() || answers.size() < 2 || answers.size() > 4) {
            System.out.println("A question needs text and 2 to 4 answers");
            return false;
        }
        if (answers.stream().map(Answer::text).distinct().count() != answers.size()) {
            System.out.println("Answers must be different");
            return false;
        }
        if (answers.stream().filter(Answer::correct).count() != 1) {
            System.out.println("Exactly one answer must be correct");
            return false;
        }
        return true;
    }
}