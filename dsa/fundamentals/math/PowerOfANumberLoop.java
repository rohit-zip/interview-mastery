package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: PowerOfANumberLoop
*/

public class PowerOfANumberLoop {
    static void main() {
        System.out.println(power(2, 10));
        System.out.println(power(3, 0));
        System.out.println(power(-2, 5));
    }

    static long power(int n, int p) {
        long result = 1;
        for (int i = 0 ; i < p ; i++) {
            result *= n;
        }
        return result;
    }
}
