package Lesson5;

import java.util.Scanner;

public class Fibonacci {
    public static int fibonacci(int n) {
        if (n == 1) {
            return 1;
        }

        if (n == 0) {
            return 0;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter a number to find out it's fibonacci: ");
        int number = scanner.nextInt();
        System.out.println(fibonacci(number));
    }
}
