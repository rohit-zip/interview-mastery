package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern21SymmetricVoid
*/

public class Pattern21SymmetricVoid {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= 2 * n ; i++) {
            int stars = i <= n ? n - (i - 1) : i - n;
            int gaps = 2 * (n - stars);
            for (int j = 1 ; j <= stars ; j++) {
                System.out.print("*");
            }
            for (int j = 1 ; j <= gaps ; j++) {
                System.out.print(" ");
            }
            for (int j = 1 ; j <= stars ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
