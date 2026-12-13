package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: PrintAllDivisors
*/

import java.util.List;
import java.util.Locale;

public class PrintAllDivisors {
    static void main() {
        System.out.println(divisors(36));
        System.out.println(divisors(13));
        System.out.println(divisors(1));
    }

    static String divisors(int n) {
        StringBuilder sm = new StringBuilder();
        StringBuilder lg = new StringBuilder();
        for (int i = 1 ; i <= n/i ; i++) {
            if (n % i == 0) {
                sm.append(i).append(" ");
                if (i != n/i) lg.append(n/i).append(" ");
            }
        }
        return sm.append(lg).toString().trim();
    }
}
