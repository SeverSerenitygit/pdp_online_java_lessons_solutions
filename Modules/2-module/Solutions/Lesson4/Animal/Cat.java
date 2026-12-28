package Lesson4.Animal;

public class Cat extends Animal{
    @Override
    void live() {
        System.out.println("Cat is living!");
    }

    void eat() {
        System.out.println("Cat is eating cat treats!");
    }
}
