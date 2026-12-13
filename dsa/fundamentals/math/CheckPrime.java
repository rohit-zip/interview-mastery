package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: CheckPrime
*/

public class CheckPrime {
    static void main() {
        System.out.println(isPrime(1));
        System.out.println(isPrime(2));
        System.out.println(isPrime(29));
        System.out.println(isPrime(49));
    }

    static boolean isPrime(int n) {
        if (n == 1) return false;
        for (int i = 2 ; i <= n/i ; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
