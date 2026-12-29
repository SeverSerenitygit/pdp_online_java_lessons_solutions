package Lesson5.Animal;

public class Cat implements Animal, Pet {
    public void eat() {
        System.out.println("Cat is eating");
    }

    public void makeNoise() {
        System.out.println("Cat is meowing");
    }

    public void sleep() {
        System.out.println("Cat is sleeping");
    }

    public void waitForOwner() {
        System.out.println("Cat is waiting for owner");
    }

    public void callOwner() {
        System.out.println("Cat is calling for owner");
    }
}

