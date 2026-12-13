
import java.util.Scanner;

public class problem3 {

    static int total(int[] marks) {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        return sum;
    }

    static double average(int[] marks) {
        return total(marks) / 5.0;
    }

    static boolean passCheck(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }
        return true;
    }

    static char grade(double avg, boolean pass) {
        if (!pass) {
            return 'F';
        }
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 55) {
            return 'C';
        } else {
            return 'D';
        }
    }

    static void highestLowest(int[] marks, String[] subjects) {
        int max = 0, min = 0;

        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[max]) {
                max = i;
            }
            if (marks[i] < marks[min]) {
                min = i;
            }
        }

        System.out.println("Highest: " + subjects[max] + " = " + marks[max]);
        System.out.println("Lowest: " + subjects[min] + " = " + marks[min]);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] subjects = {
            "Java", "Database", "Web Technology",
            "Computer Networks", "Software Testing"
        };

        int[] marks = new int[5];

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        for (int i = 0; i < marks.length; i++) {

            System.out.print("Enter marks for " + subjects[i] + ": ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                i--;
            }
        }

        int sum = total(marks);
        double avg = average(marks);
        boolean pass = passCheck(marks);
        char g = grade(avg, pass);

        System.out.println("\n----- RESULT SUMMARY -----");

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + sum);
        System.out.println("Average: " + avg);

        if (pass) {
            System.out.println("Status: PASS");
        } else {
            System.out.println("Status: FAIL");
        }

        System.out.println("Grade: " + g);

        highestLowest(marks, subjects);

        sc.close();
    }
}
