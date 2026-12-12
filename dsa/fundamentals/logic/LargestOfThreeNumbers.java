package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: LargestOfThreeNumbers
*/

public class LargestOfThreeNumbers {
    static void main() {
        int a = 7, b = 7, c = 2;
        int max = max(a, b, c);
        System.out.println(max);
    }

    static int max(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }
}
