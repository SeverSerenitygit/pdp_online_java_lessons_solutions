package Lesson5.Person;

public class Student extends Person {

    @Override
    void speak() {
        System.out.println("Student is speaking!");
    }

    @Override
    void walk() {
        System.out.println("Student is walking!");
    }
}
