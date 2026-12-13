package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: ArmstrongNumber
*/

public class ArmstrongNumber {
    static void main() {
        System.out.println(isArmstrong(153));
        System.out.println(isArmstrong(9474));
        System.out.println(isArmstrong(123));
    }

    static boolean isArmstrong(int n) {
        int on = n;
        int ams = 0;
        int digits = countDigits(n);
        while (n != 0) {
            int ld = n % 10;
            ams += Math.pow(ld, digits);
            n /= 10;
        }
        return ams == on;
    }

    static int countDigits(int n) {
        int counter = 0;
        while (n != 0) {
            counter++;
            n /= 10;
        }
        return counter;
    }
}
