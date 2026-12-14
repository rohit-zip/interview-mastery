package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: DecimalToBinary
*/

public class DecimalToBinary {
    static void main() {
        System.out.println(toBinary(13));
        System.out.println(toBinary(0));
        System.out.println(toBinary(8));
    }

    static int toBinary(int n) {
        if (n == 0) return 0;
        int p = 1;
        int rv = 0;
        while (n != 0) {
            int rem = n % 2;
            rv = rv + rem * p;
            n = n/2;
            p = p * 10;
        }
        return rv;
    }

    static String toBinaryString(int n) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(n % 2);
            n /= 2;
        }
        return sb.reverse().toString();
    }
}
