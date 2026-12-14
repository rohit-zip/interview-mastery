package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: PrintPrimesUpToN
*/

import java.util.ArrayList;
import java.util.List;

public class PrintPrimesUpToN {
    static void main() {
        System.out.println(printPrime(20));
        System.out.println(printPrime(2));
        System.out.println(printPrime(1));
    }

    static List<Integer> printPrime(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 2 ; i <= n ; i++) {
            if (isPrime(i)) list.add(i);
        }
        return list;
    }

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2 ; i <= n / i ; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
