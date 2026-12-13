package dsa.fundamentals.patterns;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: Pattern16LetterRamp
*/

public class Pattern16LetterRamp {
    static void main() {
        print(5);
    }

    static void print(int n) {
        int c = 'A';
        for (int i = 0 ; i < n ; i++) {
            for (int j = 0 ; j <= i ; j++) {
                System.out.print((char) (c));
            }
            c++;
            System.out.println();
        }
    }
}
