package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: ReadTwoNumbersAndPrintTheirSum
*/

import java.util.Scanner;

public class ReadTwoNumbersAndPrintTheirSum {
    /**
     * Input can be -10^9 to 10^9
     * So it will be better to take long
     */
    static void main() {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        System.out.println(sum(a, b));
    }

    static long sum(long a, long b) {
        return a + b;
    }
}
