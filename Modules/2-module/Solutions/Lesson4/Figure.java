package Lesson4;

import java.util.*;

public class Figure {

    // Square (Kvadrat) calculation
    public static double calculatePerimeter(double num1) {
        return num1*4;
    }

    // Rectangle (To'g'ri to'rtburchak) calculation
    public static double calculatePerimeter(double num1, double num2) {
        return 2 * (num1 + num2);
    }

    // Triangle (uch burchak) calculation
    public static double calculatePerimeter(double num1, double num2, double num3) {
        return num1 + num2 + num3;
    }

    // Pentagon (besh burchak) calculation
    public static double calculatePerimeter(double num1, double num2, double num3, double num4, double num5) {
        return num1 + num2 + num3 + num4 + num5;
    }

    public static void main (String[] args) {
        double squareResult = Figure.calculatePerimeter(5.3);
        System.out.println(squareResult);

        double rectangleResult = Figure.calculatePerimeter(3.2, 8.3);
        System.out.println(rectangleResult);

        double triangleResult = Figure.calculatePerimeter(2.5, 3, 4.0);
        System.out.println(triangleResult);

        double pentagonResult = Figure.calculatePerimeter(12, 10, 7, 9, 8);
        System.out.println(pentagonResult);
    }
}

