package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern12NumberCrown
*/

public class Pattern12NumberCrown {
    static void main() {
        print(4);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i ; j++) {
                System.out.print(j);
            }
            for (int j = 1 ; j <= 2 * (n - i) ; j++) {
                System.out.print(" ");
            }
            for (int j = i ; j >= 1 ; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
