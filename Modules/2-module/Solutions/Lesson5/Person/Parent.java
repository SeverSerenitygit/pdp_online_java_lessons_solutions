package Lesson5.Person;

public class Parent extends Person {

    @Override
    void speak() {
        System.out.println("Parent is speaking!");
    }

    @Override
    void walk() {
        System.out.println("Parent is walking!");
    }
}
