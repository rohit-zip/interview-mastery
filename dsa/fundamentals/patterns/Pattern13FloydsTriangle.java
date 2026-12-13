package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern13FloydsTriangle
*/

public class Pattern13FloydsTriangle {
    static void main() {
        print(5);
    }

    static void print(int n) {
        int c = 1;
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= i ; j++) {
                System.out.print(c + "\t");
                c++;
            }
            System.out.println();
        }
    }
}
