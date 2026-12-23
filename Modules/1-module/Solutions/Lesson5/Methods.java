package Lesson5;

public class Methods {
    public static int add(int first, int second) {
        return first + second;
    }

    public static int multiply(int first, int second) {
        return first*second;
    }

    public static int powerOfThree(int n) {
        return n*n*n;
    }

    public static void swap(int a, int b) {
        System.out.println("a :" + b);
        System.out.println("b :" + a);
        // since java is pass-by-value, changing values using primitive type is not possible
        // it can be done using objects however those topics are not covered yet!
    }
}
