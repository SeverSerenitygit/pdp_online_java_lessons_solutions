package Lesson4;

import java.util.Scanner;

public class ifTasks1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

//        if (number > 0) {
//            number++;
//        }
//
//        if (number > 0) {
//            number++;
//        } else {
//            number-=2;
//        }

        if (number > 0) {
            number++;
        } else if (number < 0) {
            number-=2;
        } else {
            number = 10;
        }

        System.out.println(number);
    }
}
