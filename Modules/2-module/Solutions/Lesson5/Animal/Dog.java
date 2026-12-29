package Lesson5.Animal;

public class Dog implements Animal, Pet {
    public void eat() {
        System.out.println("Dog is eating");
    }

    public void makeNoise() {
        System.out.println("Dog is barking");
    }

    public void sleep() {
        System.out.println("Dog is sleeping");
    }

    public void waitForOwner() {
        System.out.println("Dog is waiting for owner");
    }

    public void callOwner() {
        System.out.println("Dog is calling for owner");
    }
}

