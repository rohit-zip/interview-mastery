package dsa.fundamentals.arrays;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: CheckIfAnArrayIsSorted
*/

public class CheckIfAnArrayIsSorted {
    static void main() {
        System.out.println(isSorted(new int[]{1, 2, 2, 5}));
        System.out.println(isSorted(new int[]{3, 1, 2}));
        System.out.println(isSorted(new int[]{4}));
    }

    static boolean isSorted(int[] arr) {
        for (int i = 1 ; i < arr.length ; i++) {
            if (arr[i] < arr[i - 1]) {
                return false; // equal neighbours are fine
            }
        }
        return true;
    }
}
