package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern04RepeatedNumberTriangle
*/

public class Pattern04RepeatedNumberTriangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i ; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
