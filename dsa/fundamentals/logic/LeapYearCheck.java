package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: LeapYearCheck
*/

public class LeapYearCheck {
    static void main() {
        System.out.println(isLeapYear(2024));
        System.out.println(isLeapYear(1900));
        System.out.println(isLeapYear(2000));
        System.out.println(isLeapYear(2023));
    }

    /**
     * A year is considered as leap year
     *  - if divisible by 400 OR
     *  - if divisible by 4 but not 100
     * @param year
     * @return
     */
    static boolean isLeapYear(int year) {
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) return true;
        return false;
    }
}
