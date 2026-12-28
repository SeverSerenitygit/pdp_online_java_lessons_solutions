package Lesson4.Device;

import java.util.*;

public class Device {
    String name;
    boolean isRunning;

    void work() {
        System.out.println("Device is working!");
    }

    void turnOn() {
        isRunning = true;
    }

    void turnOff() {
        isRunning = false;
    }

}

