package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: SumOfDigits
*/

public class SumOfDigits {
    static void main() {
        System.out.println(sum(1234));
        System.out.println(sum(0));
        System.out.println(sum(-507));
    }

    static int sum(int n) {
        int sum = 0;
        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }
        return Math.abs(sum);
    }
}
