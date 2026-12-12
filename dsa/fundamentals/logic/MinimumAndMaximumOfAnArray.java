package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: MinimumAndMaximumOfAnArray
*/

public class MinimumAndMaximumOfAnArray {
    static void main() {
        System.out.println(minMax(new int[]{4, -2, 9, 0, 9, 3}));
        System.out.println(minMax(new int[]{-5, -1, -9}));
        System.out.println(minMax(new int[]{42}));
    }

    static String minMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int a : arr) {
            if (a > max) max = a;
            if (a < min) min = a;
        }
        return "Min: " + min + ", Max: " + max;
    }
}
