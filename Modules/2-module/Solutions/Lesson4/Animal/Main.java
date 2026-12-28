package Lesson4.Animal;

import Lesson4.Device.Car;
import Lesson4.Device.Device;
import Lesson4.Device.Phone;
import Lesson4.Device.Tv;

public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Animal();
        animal1.live();
        animal1.eat();

        Cat cat1 = new Cat();
        cat1.live();
        cat1.eat();

        Dog dog1 = new Dog();
        dog1.live();
        dog1.eat();

        Mouse mouse1 = new Mouse();
        mouse1.live();
        mouse1.eat();
    }
}
