package dsa.fundamentals.arrays;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: LargestElementInAnArray
*/

public class LargestElementInAnArray {
    static void main() {
        System.out.println(max(new int[]{3, 9, 2, 9, 1}));
        System.out.println(max(new int[]{-5, -2, -8}));
        System.out.println(max(new int[]{7}));
    }

    static int max(int[] arr) {
        int max = arr[0]; // not 0 as all elements can be zero
        for (int a : arr) {
            if (a > max) max = a;
        }
        return max;
    }
}
