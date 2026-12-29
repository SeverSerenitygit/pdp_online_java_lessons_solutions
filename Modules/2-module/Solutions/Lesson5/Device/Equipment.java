package Lesson5.Device;

public abstract class Equipment implements Device{
    boolean isRunning;

    abstract void work();
    void turnOn() {
        isRunning = true;
    }

    void turnOff() {
        isRunning = false;
    }
}
