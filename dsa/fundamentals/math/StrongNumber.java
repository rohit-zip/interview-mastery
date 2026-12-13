package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: StrongNumber
*/

public class StrongNumber {

    static final int[] FACT = new int[10];

    static {
        FACT[0] = 1;
        for (int i = 1 ; i <= 9 ; i++) {
            FACT[i] = FACT[i - 1] * i;
        }
    }

    static void main() {
        System.out.println(isStrong(145));
        System.out.println(isStrong(123));
        System.out.println(isStrong(40585));
    }

    static boolean isStrong(int n) {
        int on = n;
        int strong = 0;
        while (n != 0) {
            int ld = n % 10;
            strong += factorial(ld);
            n /= 10;
        }
        return on == strong;
    }

    static int factorial(int n) {
        int fact = 1;
        for (int i = 2 ; i <= n ; i++) {
            fact *= i;
        }
        return fact;
    }
}
