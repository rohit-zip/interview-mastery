package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern05InvertedStarTriangle
*/

public class Pattern05InvertedStarTriangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= n + 1 - i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
