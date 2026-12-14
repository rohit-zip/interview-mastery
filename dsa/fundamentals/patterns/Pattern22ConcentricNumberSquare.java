package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern22ConcentricNumberSquare
*/

public class Pattern22ConcentricNumberSquare {
    static void main() {
        print(4);
    }

    static void print(int n) {
        int size = 2 * n - 1;
        for (int i = 0 ; i < size ; i++) {
            for (int j = 0 ; j < size ; j++) {
                int top = i, left = j, bottom = size - 1 - i, right = size - 1 - j;
                int d = Math.min(Math.min(top, left), Math.min(bottom, right));
                System.out.print(n - d);
            }
            System.out.println();
        }
    }
}
