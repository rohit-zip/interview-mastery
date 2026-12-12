package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern01StarRectangle
*/

public class Pattern01StarRectangle {
    static void main() {
        print(4);
    }

    static void print(int n) {
        for (int i = 0 ; i < n ; i++) {
            for (int j = 0 ; j < n ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
