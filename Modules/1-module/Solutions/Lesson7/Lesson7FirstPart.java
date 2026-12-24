package Lesson7;

import java.util.Arrays;

public class Lesson7FirstPart {
    public static int[] powersOf2(int times) {
        int[] powersOf2 = new int[times];

        int power = 1;
        for (int i = 0; i < times; i++) {
            powersOf2[i] = power;
            power *= 2;
        }
        return powersOf2;
    }

    public static int[] reverse(int[] arr) {
        int[] reverse = new int[arr.length];

        for (int i = arr.length - 1, j = 0; i >= 0; i--, j++) {
            reverse[j] = arr[i];
        }
        return reverse;
    }

    // provide findOdd parameter true to find odd numbers or provide false to find evens
    public static int[] findOddsOrEven(int[] arr, boolean findOdd) {
        int counter = 0;
        int oddOrEven = 0;

        if (findOdd) {
            oddOrEven = 1;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == oddOrEven) {
                counter++;
            }
        }

        int[] result = new int[counter];
        counter = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == oddOrEven) {
                result[counter] = arr[i];
                counter++;
            }
        }

        // to make the cycling only once, Java collection can be used! (not covered yet)

        return result;
    }

    public static void main(String[] args) {
        // find powers of 2
        int[] result0 = Lesson7FirstPart.powersOf2(7);
        System.out.println(Arrays.toString(result0));

        // reverse the array
        int[] result1 = Lesson7FirstPart.reverse(result0);
        System.out.println(Arrays.toString(result1));

        // combined finding odds and evens into one method and testing both features
        int[] original = {5, 2, 9, 4, 6, 7, 0, 1};
        int[] odds = Lesson7FirstPart.findOddsOrEven(original, true);
        int[] evens = Lesson7FirstPart.findOddsOrEven(original, false);
        System.out.println(Arrays.toString(odds));
        System.out.println(Arrays.toString(evens));
    }
}
