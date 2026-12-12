package dsa.dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: CountPositivesNegativesAndZeros
*/

public class CountPositivesNegativesAndZeros {
    static void main() {
        System.out.println(count(new int[]{3,-1,0,7,-5,0,2}));
        System.out.println(count(new int[]{-4,-4}));
    }

    static String count(int[] arr) {
        int p = 0, n = 0, z = 0;
        for (int x : arr) {
            if (x < 0) n++;
            else if (x > 0) p++;
            else z++;
        }
        return "Positives: " + p + ", Negatives: " + n + ", Zeros: " + z;
    }
}
