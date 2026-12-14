package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: GCDOfTwoNumbers
*/

public class GCDOfTwoNumbers {
    static void main() {
        System.out.println(gcd(48, 18));
        System.out.println(gcd(17, 5));
        System.out.println(gcd(0, 7));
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
