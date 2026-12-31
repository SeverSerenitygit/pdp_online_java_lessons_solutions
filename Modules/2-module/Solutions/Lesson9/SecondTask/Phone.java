package Lesson9.SecondTask;

public class Phone {
    String name;
    Model model;
    int storage;

    public Phone(String name, Model model, int storage) {
        this.name = name;
        this.model = model;
        this.storage = storage;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                ", Model: " + model +
                ", Storage: " + storage + "GB";
    }
}
