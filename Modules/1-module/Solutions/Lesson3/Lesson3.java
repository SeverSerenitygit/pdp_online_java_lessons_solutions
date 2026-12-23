package Lesson3;

public class Lesson3 {
    public static void main(String[] args) {
        // First Task: 23 va 45 sonlar tengligi
        if (23 == 45) { // always false
            System.out.println("23 == 35 Not Equal");
        } else {
            System.out.println("23 == 35 Equal");
        }

        // Second Task: 7 ni 5chi darajasini ekran chiqazuvchi dasturni yozing
        System.out.println(Math.pow(7, 5)); // using Math.pow to find power of a number

        // Third Task: a va b kattaligini taqqoslovchi
        int a = 6, b = 5;
        if (a > b) { // always true
            System.out.println(a);
        } else {
            System.out.println(b);
        }
    }
}
