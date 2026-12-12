package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern08InvertedStarPyramid
*/

public class Pattern08InvertedStarPyramid {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i - 1 ; j++) {
                System.out.print(" ");
            }
            for (int j = 1 ; j <= 2 * (n - i) + 1 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
