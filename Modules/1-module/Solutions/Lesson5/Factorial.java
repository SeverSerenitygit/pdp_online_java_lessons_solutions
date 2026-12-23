package Lesson5;

import java.util.Scanner;

public class Factorial {
    static int factorial(int n) {
        if (n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter a number to find out it's factorial: ");
        int number = scanner.nextInt();
        System.out.println(factorial(number));
    }
}
