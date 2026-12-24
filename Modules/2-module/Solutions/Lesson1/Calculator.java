package Lesson1;

public class Calculator {
    double firstNumber;
    double secondNumber;
    char mathSign;
    double result;

    Calculator(double firstNumber, double secondNumber, char mathSign) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.mathSign = mathSign;
    }

    public void calculate() {
        if (mathSign == '\0') {
            System.out.println("Math sign not provided!");
        } else {
            switch (
                    mathSign) {
                case '+':
                    result = firstNumber + secondNumber;
                    break;
                case '-':
                    result = firstNumber - secondNumber;
                case '/':
                    result = firstNumber / secondNumber;
                case '*':
                    result = firstNumber * secondNumber;
                    break;
                default:
                    System.out.println("""
                    Please provide one of the available Math Signs:
                    + -> addition
                    - -> subtraction
                    / -> division
                    * -> multiplication
                    """);
                    break;
            }
        }
    }

    public void printResult() {
        System.out.println("%s %s %s = %s".formatted(firstNumber, mathSign, secondNumber, result));
    }

    public static void main(String[] args) {
        Calculator addition = new Calculator(7.4, 9.0, '+');
        addition.calculate();
        addition.printResult();
        Calculator error = new Calculator(5.3, 0.6, ')');
        error.calculate();
    }
}

