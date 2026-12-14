package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern19HollowRectangle
*/

public class Pattern19HollowRectangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= n ; j++) {
                boolean border = i == 1 || i == n || j == 1 || j == n;
                System.out.print(border ? "*" : " ");
            }
            System.out.println();
        }
    }
}
