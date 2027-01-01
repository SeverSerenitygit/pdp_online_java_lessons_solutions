package Lesson10.Final.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Question extends GenericClass implements Quiz {
    /** specifies maximum number of answers a question can have */
    private static final int MAX_ANSWERS = 4;
    private String question;
    /** List to hold Answers for a question */
    private List<Answer> listOfAnswer = new ArrayList<>();

    /**
     * constructor to accept both question and the list of answers
     * @param question question text
     * @param answers list of answers
     */
    public Question(String question, List<Answer> answers) {
        this.question = question;
        addAll(answers);
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<Answer> getListOfAnswer() {
        return List.copyOf(listOfAnswer);
    }

    /**
     * method to check whatever answers can be added to the question
     * @return {@code true} if answer can be added {@code false} otherwise
     */
    private boolean canAddAnswer() {
        return listOfAnswer.size() < MAX_ANSWERS;
    }

    /**
     * method to print Question text and it's available answers
     */
    public void show() {
        System.out.println("Question: " + question);
        System.out.println("Answers: ");

        AtomicInteger index = new AtomicInteger(1);
        listOfAnswer.forEach(answer ->
                System.out.println(index.getAndIncrement() + ". " + answer.text())
        );
    }

    /**
     * method to get correct answer's index from the list
     * @return index of the correct answer
     */
    public int getCorrectAnswerIndex() {
        for (int i = 0; i < listOfAnswer.size(); i++) {
            if (listOfAnswer.get(i).correct()) {
                return i;
            }
        }

        return -1;

    }

    /**
     * method to add answer to a question
     * @param answer answer being added to a question
     * @return {@code true} if answer successfully added to a question {@code false} otherwise
     */
    public boolean add(Answer answer) {
        // check whatever there are already four answers
        if (!canAddAnswer()) {
            System.out.println("Four answers have already been provided, can't add more!");
            return false;
        }

        Iterator<Answer> it = listOfAnswer.iterator();
        while (it.hasNext()) {
            if (it.next().text().equals(answer.text())) {
                System.out.println("Duplicate answer!");
                return false;
            }
        }

        listOfAnswer.add(answer);
        return true;
    }

    /**
     * method to add answer to a question in specific index
     * @param answer answer being added to a question
     * @param index specify index to add answer at
     * @return {@code true} if answer successfully added to a question {@code false} otherwise
     */
    public boolean add(Answer answer, int index) {
        // check whatever there are already four answers
        if (!canAddAnswer()) {
            System.out.println("Four answers have already been provided, can't add more!");
            return false;
        }

        Iterator<Answer> it = listOfAnswer.iterator();
        while (it.hasNext()) {
            if (it.next().text().equals(answer.text())) {
                System.out.println("Duplicate answer!");
                return false;
            }
        }

        listOfAnswer.add(index, answer);
        return true;
    }

    /**
     * method to add answers to a question at once
     * @param answers list of answers to add to a question
     * @return {@code true} if answers successfully added to a question {@code false} otherwise
     */
    public boolean addAll(List<Answer> answers) {
        if (listOfAnswer.size() + answers.size() > MAX_ANSWERS) {
            System.out.println("question can not contain more than four answers!");
            return false;
        }

        for (int i = 0; i < answers.size(); i++) {
            for (int j = i + 1; j < answers.size(); j++) {
                if (answers.get(i).text().equals(answers.get(j).text())) {
                    System.out.println("Duplicate answer is found from given list!");
                    return false;
                }
            }
        }

        for (Answer answer : listOfAnswer) {
            for (Answer givenAnswer : answers) {
                if (answer.text().equals(givenAnswer.text())) {
                    System.out.println("Duplicate answer is found from saved answers!");
                    return false;
                }
            }
        }

        listOfAnswer.addAll(answers);
        return true;
    }

    /**
     * method to delete answer from a question
     * @param answer answer being removed
     * @return {@code true} if answer successfully removed from a question {@code false} otherwise
     */
    public boolean delete(Answer answer) {
        return listOfAnswer.remove(answer);
    }

    /**
     * method to delete answer from a question in specific index
     * @param index specifying the index to delete
     * @return {@code true} if answer successfully removed from a question {@code false} otherwise
     */
    public boolean delete(int index) {
        try {
            listOfAnswer.remove(index);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Please enter valid index (IndexOutOfBoundException)");
            return false;
        }

        return true;
    }
}
