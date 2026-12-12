package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern07StarPyramid
*/

public class Pattern07StarPyramid {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 0 ; i < n ; i++) {
            for (int j = 0 ; j < n - i - 1 ; j++) {
                System.out.print(" ");
            }
            for (int k = 0 ; k < 2*i + 1 ; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
