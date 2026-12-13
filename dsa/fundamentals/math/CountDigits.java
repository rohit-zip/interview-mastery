package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: CountDigits
*/

public class CountDigits {
    static void main() {
        System.out.println(countDigits(12345));
        System.out.println(countDigits(0));
        System.out.println(countDigits(-907));
    }

    static int countDigits(int n) {
        int counter = 0;
        if (n == 0) return 1;
        while (n != 0) {
            counter++;
            n /= 10;
        }
        return counter;
    }
}
