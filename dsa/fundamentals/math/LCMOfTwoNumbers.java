package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: LCMOfTwoNumbers
*/

public class LCMOfTwoNumbers {
    static void main() {
        System.out.println(lcm(4, 6));
        System.out.println(lcm(21, 6));
        System.out.println(lcm(7, 13));
    }

    static int lcm(int a, int b) {
        return a * b / gcd(a, b);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}
