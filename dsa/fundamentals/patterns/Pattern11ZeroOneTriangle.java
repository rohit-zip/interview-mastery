package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern11ZeroOneTriangle
*/

public class Pattern11ZeroOneTriangle {
    static void main() {
        optimized(6);
    }

    static void optimized(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i ; j++) {
                System.out.print((i + j) % 2 == 0 ? "1\t" : "0\t");
            }
            System.out.println();
        }
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i ; j++) {
                if (i % 2 == 0) {
                    if (j % 2 == 0) {
                        System.out.print("1\t");
                    } else {
                        System.out.print("0\t");
                    }
                } else {
                    if (j % 2 == 0) {
                        System.out.print("0\t");
                    } else {
                        System.out.print("1\t");
                    }
                }
            }
            System.out.println();
        }
    }
}
