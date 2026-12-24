package Lesson1.Todo;

import java.time.LocalDate;

public class TodoTask {
    String name;
    LocalDate deadline;
    boolean isCompleted = false;
    boolean isDeleted = false;

    TodoTask(String name, LocalDate deadline) {
        this.name = name;
        this.deadline = deadline;
    }

    public void done() {
        isCompleted = true;
    }

    public void deleted() {
        isDeleted = true;
    }

    public void printTask() {
        System.out.println("%s %s %s".formatted(name, deadline, isCompleted));
    }
}

