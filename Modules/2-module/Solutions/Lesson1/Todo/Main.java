package Lesson1.Todo;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        TodoManager todo = new TodoManager();

        TodoTask task1 = new TodoTask(
                "Learn Java",
                LocalDate.of(2026, 12, 25)
        );

        TodoTask task2 = new TodoTask(
                "Practice OOP",
                LocalDate.of(2026, 12, 26)
        );

        TodoTask task3 = new TodoTask(
                "Learn Arrays",
                LocalDate.of(2026, 12, 27)
        );

        todo.addTask(task1);
        todo.addTask(task2);
        todo.addTask(task3);

        task1.done();
        task2.deleted();

        todo.printUncompletedTasks();
    }
}

