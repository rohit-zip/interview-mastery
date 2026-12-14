package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: PerfectNumber
*/

import java.util.ArrayList;
import java.util.List;

public class PerfectNumber {
    static void main() {
        System.out.println(isPerfect(6));
        System.out.println(isPerfect(28));
        System.out.println(isPerfect(12));
        System.out.println(isPerfect(1));
    }

    static boolean isPerfect(int n) {
        if (n < 2) return false;
        int sum = 0;
        for (int i = 1 ; i <= n/i ; i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n/i) sum += n/i;
            }
        }
        return sum == n;
    }
}
