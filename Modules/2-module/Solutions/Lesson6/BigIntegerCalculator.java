package Lesson6;

import java.math.BigInteger;

public class BigIntegerCalculator {
    public static BigInteger add(BigInteger num1, BigInteger num2) {
        return num1.add(num2);
    }

    public static BigInteger subtract(BigInteger num1, BigInteger num2) {
        return num1.subtract(num2);
    }

    public static BigInteger multiply(BigInteger num1, BigInteger num2) {
        return num1.multiply(num2);
    }

    public static BigInteger divide(BigInteger num1, BigInteger num2) {
        return num1.divide(num2);
    }

    public static BigInteger remainder(BigInteger num1, BigInteger num2) {
        return num1.remainder(num2);
    }
}
