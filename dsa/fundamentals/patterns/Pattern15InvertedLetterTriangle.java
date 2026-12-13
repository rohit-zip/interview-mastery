package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern15InvertedLetterTriangle
*/

public class Pattern15InvertedLetterTriangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 0 ; i < n ; i++) {
            for (int j = 0 ; j < n - i ; j++) {
                System.out.print((char) ('A' + j));
            }
            System.out.println();
        }
    }
}
