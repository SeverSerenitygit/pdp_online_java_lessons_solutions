package Lesson10.Final.service;

import Lesson10.Final.model.Answer;
import Lesson10.Final.model.Question;

import java.util.Arrays;
import java.util.List;

public class QuestionService {
    private static final int MAX_QUESTIONS = 10;
    private final Question[] questions = new Question[MAX_QUESTIONS];
    private int questionCount = 0;

    public QuestionService() {
        create("2 + 2 = ?", List.of(
                new Answer("3", false), new Answer("5", false),
                new Answer("4", true), new Answer("9", false)));
        create("Which keyword creates an object in Java?", List.of(
                new Answer("new", true), new Answer("class", false)));
    }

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

    public Question[] getQuestions() {
        return Arrays.copyOf(questions, questionCount);
    }

    private boolean exists(int index) {
        if (index < 0 || index >= questionCount) {
            System.out.println("Question not found");
            return false;
        }
        return true;
    }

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
