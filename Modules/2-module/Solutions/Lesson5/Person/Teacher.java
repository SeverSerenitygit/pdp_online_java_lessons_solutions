package Lesson5.Person;

public class Teacher extends Person {

    @Override
    void speak() {
        System.out.println("Teacher is speaking!");
    }

    @Override
    void walk() {
        System.out.println("Teacher is walking!");
    }
}
