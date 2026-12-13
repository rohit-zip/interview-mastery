package dsa.fundamentals.arrays;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: SecondLargestElementWithoutSorting
*/

public class SecondLargestElementWithoutSorting {
    static void main() {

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
