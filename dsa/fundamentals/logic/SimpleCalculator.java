package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: SimpleCalculator
*/

public class SimpleCalculator {
    static void main() {
        System.out.println(calculate(8, '+', 3));
        System.out.println(calculate(8, '/', 3));
        System.out.println(calculate(8, '%', 3));
        System.out.println(calculate(7, '/', 0));
        System.out.println(calculate(8, '^', 3));
    }

    static String calculate(int a, char op, int b) {
        return switch (op) {
            case '+' -> String.valueOf(a + b);
            case '-' -> String.valueOf(a - b);
            case '*' -> String.valueOf(a * b);
            case '/' -> b == 0 ? "Cannot divide by 0" : String.valueOf(a / b);
            case '%' -> b == 0 ? "Cannot divide by 0" : String.valueOf(a % b);
            default -> "Invalid Operator";
        };
    }
}
