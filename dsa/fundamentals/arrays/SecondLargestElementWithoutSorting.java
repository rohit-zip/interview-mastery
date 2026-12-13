package dsa.fundamentals.arrays;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: SecondLargestElementWithoutSorting
*/

public class SecondLargestElementWithoutSorting {
    static void main() {
        System.out.println(secondLargest(new int[]{12, 35, 1, 10, 34, 1}));
        System.out.println(secondLargest(new int[]{10, 10, 10}));
        System.out.println(secondLargest(new int[]{5, 9, 9, 3}));
    }

    static int secondLargest(int[] arr) {
        int l = -1, sl = -1;
        for (int a : arr) {
            if (a > l) {
                sl = l;
                l = a;
            } else if (a < l && a > sl) { // here we have to give a < l otherwise if there is duplicate element {10, 20, 20, 5} then it will not give the correct answer for the distinct element
                sl = a;
            }
        }
        return sl;
    }
}
