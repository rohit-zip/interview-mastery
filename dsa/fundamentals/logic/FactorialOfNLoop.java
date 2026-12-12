package dsa.dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: FactorialOfNLoop
*/

public class FactorialOfNLoop {
    static void main() {
        System.out.println(factorial(5));
        System.out.println(factorial(0));
        System.out.println(factorial(20));
    }

    static long factorial(int n) {
        long fact = 1;
        for (int i = 1 ; i <= n ; i++) {
            fact *= i;
        }
        return fact;
    }
}
