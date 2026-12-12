package dsa.dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: EvenOrOdd
*/

public class EvenOrOdd {
    static void main() {
        boolean isEven = isEven(0);
        System.out.println(isEven ? "Even" : "Odd");
    }

    /**
     * If we add n % 2 == 1 then it will fail on -7
     * As in java -7 % 2 = -1
     * That's the reason we have to use n % 2 == 0
     * @param n
     * @return
     */
    static boolean isEven(int n) {
        if (n == 0) return true;
        if (n % 2 == 0) return true;
        else return false;
    }
}
