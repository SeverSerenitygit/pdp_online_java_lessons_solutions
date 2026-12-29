package Lesson5.Animal;

public class Lion implements Animal, Wild {

    @Override
    public void eat() {
        System.out.println("Lion is eating");
    }

    @Override
    public void makeNoise() {
        System.out.println("Lion is roaring");
    }

    @Override
    public void sleep() {
        System.out.println("Lion is sleeping");
    }

    @Override
    public void huntForFood() {
        System.out.println("Lion is hunting for food");
    }
}

