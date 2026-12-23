package Lesson4;

import java.util.Scanner;

public class ifTasks2 {
    public static void main(String[] args) {
        System.out.print("Please enter three numbers: ");
        Scanner scanner = new Scanner(System.in);

        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();

//        int countOfPositive = 0;
//
//        if (first > 0) {
//            countOfPositive++;
//        }
//
//        if (second > 0) {
//            countOfPositive++;
//        }
//
//        if (third > 0) {
//            countOfPositive++;
//        }
//        System.out.println("Number of positive numbers: " + countOfPositive);

        if (first <= second && first <= third) {
            System.out.println(second + " " + third);
        } else if (second <= first && second <= third) {
            System.out.println(first + " " + third);
        } else {
            System.out.println(first + " " + second);
        }
    }
}
