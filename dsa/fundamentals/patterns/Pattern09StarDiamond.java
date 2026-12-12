package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern09StarDiamond
*/

public class Pattern09StarDiamond {
    static void main() {
        print(4);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= n-i ; j++) {
                System.out.print(" ");
            }
            for (int j = 1 ; j <= 2*i-1 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i-1 ; j++) {
                System.out.print(" ");
            }
            for (int j = 1 ; j <= 2 * (n-i) + 1 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
