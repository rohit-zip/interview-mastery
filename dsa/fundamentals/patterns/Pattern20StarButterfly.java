package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern20StarButterfly
*/

public class Pattern20StarButterfly {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= 2*n - 1 ; i++) {
            int stars = i <= n ? i : 2 * n - i;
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
