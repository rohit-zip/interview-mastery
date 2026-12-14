package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: PrintFirstNFibonacciNumbers
*/

import java.util.List;

public class PrintFirstNFibonacciNumbers {
    static void main() {
        System.out.println(fibSeries(7));
        System.out.println(fibSeries(1));
        System.out.println(fibSeries(2));
    }

    static String fibSeries(int n) {
        StringBuilder sb = new StringBuilder();
        long a = 0, b = 1;
        for (int i = 0 ; i < n ; i++) {
            sb.append(a).append(" ");
            long next = a + b;
            a = b;
            b = next;
        }
        return sb.toString().trim();
    }
}
