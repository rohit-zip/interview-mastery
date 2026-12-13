package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: ReverseANumber
*/

public class ReverseANumber {
    static void main() {
        System.out.println(reverseNumber(1234));
        System.out.println(reverseNumber(1200));
        System.out.println(reverseNumber(-45));
    }

    static int reverseNumber(int n) {
        int rev = 0;
        while (n != 0) {
            int ld = n % 10;
            rev = rev * 10 + ld;
            n /= 10;
        }
        return rev;
    }
}
