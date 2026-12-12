package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: SumOfFirstNNaturalNumbers
*/

public class SumOfFirstNNaturalNumbers {
    static void main() {
        System.out.println(sumLoop(5));
        System.out.println(sumLoop(1));
        System.out.println(sumLoop(100000));
        System.out.println(sumFormula(5));
        System.out.println(sumFormula(1));
        System.out.println(sumFormula(100000));
    }

    static long sumLoop(int n) {
        long sum = 0;
        for (int i = 1 ; i <= n ; i++) {
            sum += i;
        }
        return sum;
    }

    static long sumFormula(int n) {
        long sum = (long) n * (n + 1) / 2;
        return sum;
    }
}
