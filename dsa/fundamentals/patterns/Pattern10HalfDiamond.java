package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern10HalfDiamond
*/

public class Pattern10HalfDiamond {
    static void main() {
        absApproach(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1 ; i < n ; i++) {
            for (int j = 1 ; j <= n - i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void printOptimized(int n) {
        for (int i = 1 ; i <= 2*n -1 ; i++) {
            int stars = i <= n ? i : 2 * n - i;
            for (int j = 1 ; j <= stars ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void absApproach(int n) {
        for (int i = 1 ; i <= 2 * n - 1 ; i++) {
            for (int j = 1 ; j <= n - Math.abs(n - i) ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
