package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern17LetterHill
*/

public class Pattern17LetterHill {
    static void main() {
        print(5);
    }

    static void print(int n) {
        for (int i = 1 ; i <= n ; i++) {
            for (int j = 1 ; j <= n - i ; j++) {
                System.out.print(" ");
            }
            int c = 64;
            for (int j = 1 ; j <= 2 * i - 1 ; j++) {
                if (j <= i) c++;
                else c--;
                System.out.print((char) c);
            }
            System.out.println();
        }
    }
}
