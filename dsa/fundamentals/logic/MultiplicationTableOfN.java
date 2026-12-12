package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: MultiplicationTableOfN
*/

public class MultiplicationTableOfN {
    static void main() {
        printTable(7);
    }

    static void printTable(int n) {
        for (int i = 1 ; i <= 10 ; i++) {
            System.out.println(n + " x " + i + " = " + n * i);
        }
    }
}
