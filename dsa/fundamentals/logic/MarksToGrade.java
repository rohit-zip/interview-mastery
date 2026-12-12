package dsa.fundamentals.logic;

/*
  Developer: Rohit Parihar
  Project: interview-mastery
  GitHub: github.com/rohit-zip
  File: MarksToGrade
*/

public class MarksToGrade {
    static void main() {
        System.out.println(grade(95));
        System.out.println(grade(75));
        System.out.println(grade(59));
        System.out.println(grade(12));
        System.out.println(grade(105));
    }

    static String grade(int marks) {
        if (marks < 0 || marks > 100) return "Invalid";
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B"; // here there is no need to add the condition of <= 89
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }
}
