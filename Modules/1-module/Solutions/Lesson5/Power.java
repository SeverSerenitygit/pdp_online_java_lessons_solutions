package Lesson5;

import java.util.Scanner;

public class Power {
    public static int power(int n, int power) {
        if (power == 1) {
            return n;
        }

        return n * power(n, power - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter two number to find out power: ");
        int number = scanner.nextInt();
        int power = scanner.nextInt();
        System.out.println(power(number, power));
    }
}
