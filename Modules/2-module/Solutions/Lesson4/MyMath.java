package Lesson4;

import java.util.*;

public class MyMath {

    public static String add(String str, int num) {
        return str + num;
    }

    public static String add(String str, double num) {
        return str + num;
    }

    public static String add(String str1, String str2) {
        return str1 + str2;
    }

    public static int add(int num1, int num2) {
        return num1 + num2;
    }

    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    public static double add(double num1, int num2) {
        return num1 + num2;
    }

    public static void main (String[] args) {
        String result1 = MyMath.add("number: ", 20);
        System.out.println(result1);

        String result2 = MyMath.add("number: ", 18.7);
        System.out.println(result2);

        String result3 = MyMath.add("number: ", "92");
        System.out.println(result3);

        int result4 = MyMath.add(72, 20);
        System.out.println(result4);

        double result5 = MyMath.add(623.1, 0.6);
        System.out.println(result5);

        double result6 = MyMath.add(53.3, 20);
        System.out.println(result6);
    }
}
