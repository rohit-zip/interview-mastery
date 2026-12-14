package dsa.fundamentals.math;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: BinaryToDecimal
*/

public class BinaryToDecimal {
    static void main() {
        System.out.println(toDecimal("1101"));
        System.out.println(toDecimal("0"));
        System.out.println(toDecimal("100000"));
    }

    static int toDecimal(String n) {
        int a = Integer.parseInt(n);
        int ans = 0;
        int p = 1;
        while (a != 0) {
            int ld = a % 10;
            ans += ld * p;
            p *= 2;
            a = a / 10;
        }
        return ans;
    }

    static int toDecimalString(String s) {
        int value = 0;
        for (int i = 0; i < s.length(); i++) {
            int bit = s.charAt(i) - '0';   // '0' -> 0, '1' -> 1
            value = value * 2 + bit;       // shift left by one place, then add the bit
        }
        return value;
    }
}
