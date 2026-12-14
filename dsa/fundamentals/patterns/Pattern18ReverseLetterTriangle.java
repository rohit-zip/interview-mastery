package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern18ReverseLetterTriangle
*/

public class Pattern18ReverseLetterTriangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = n - 1 ; i >= 0 ; i--) {
            for (char ch = (char) ('A' + i) ; ch < 'A' + n ; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
