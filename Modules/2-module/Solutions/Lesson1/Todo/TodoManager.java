package Lesson1.Todo;

public class TodoManager {
    TodoTask[] tasks = new TodoTask[100];
    int count = 0;

    public void addTask(TodoTask task) {
        tasks[count] = task;
        count++;
    }

    public void printTasks() {
        for (int i = 0; i < count; i++) {
            if (!tasks[i].isDeleted) {
                tasks[i].printTask();
            }
        }
    }

    public void printUncompletedTasks() {
        for (int i = 0; i < count; i++) {
            if (!tasks[i].isDeleted && !tasks[i].isCompleted) {
                tasks[i].printTask();
            }
        }
    }
}


