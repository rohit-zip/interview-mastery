package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern06InvertedNumberTriangle
*/

public class Pattern06InvertedNumberTriangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= n + 1 - i ; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
