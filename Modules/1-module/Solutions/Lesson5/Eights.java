package Lesson5;

public class Eights {
    public static int howManyEights(int n) {
        // Base case
        if (n == 0) {
            return 0;
        }

        // check the last digit
        if (n % 10 == 8) {
            return 1 + howManyEights(n / 10);
        }

        return howManyEights(n / 10);
    }

    public static void main(String[] args) {
        System.out.println(howManyEights(188289));
    }
}
