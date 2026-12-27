package Lesson3;

public class Student extends Person{
    private long parentNumber;
    private long schoolNumber;
    private Phone phone;

    void call(long number) {
        System.out.println("Calling phone number: %s ".formatted(number));
    }
}
