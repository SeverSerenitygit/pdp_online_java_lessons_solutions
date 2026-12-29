package Lesson5.Device;

public abstract class Vehicle implements Device{
    boolean isDriving;

    abstract void drive();
    void startDriving() {
        isDriving   = true;
    }

    void stopDriving() {
        isDriving = false;
    }
}
