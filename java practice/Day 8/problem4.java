
import java.util.Scanner;

public class problem4 {

    static String[] names = new String[20];
    static String[] courses = new String[20];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    static void menu() {
        System.out.println("\n===== MINI ACADEMY =====");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search Student");
        System.out.println("4. Count Students");
        System.out.println("5. Exit");
        System.out.println("6. Update Course");
        System.out.println("7. Delete Student");
        System.out.print("Enter choice: ");
    }

    static void add() {

        if (count == 20) {
            System.out.println("List is full!");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                System.out.println("Duplicate name not allowed!");
                return;
            }
        }

        System.out.print("Enter course name: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be blank!");
            return;
        }

        names[count] = name;
        courses[count] = course;
        count++;

        System.out.println("Student added successfully!");
    }

    static void list() {

        if (count == 0) {
            System.out.println("Student list is empty!");
            return;
        }

        System.out.println("\n--- Student List ---");

        for (int i = 0; i < count; i++) {
            System.out.println("Serial No: " + (i + 1));
            System.out.println("Name: " + names[i]);
            System.out.println("Course: " + courses[i]);
            System.out.println("-------------------");
        }
    }

    static void search() {

        System.out.print("Enter student name to search: ");
        String searchName = sc.nextLine().trim();

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(searchName)) {
                System.out.println("Student Found!");
                System.out.println("Name: " + names[i]);
                System.out.println("Course: " + courses[i]);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    static void countStudents() {
        System.out.println("Total Students: " + count);
    }

    static void updateCourse() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(name)) {

                System.out.print("Enter new course: ");
                String newCourse = sc.nextLine().trim();

                if (newCourse.isEmpty()) {
                    System.out.println("Course cannot be blank!");
                    return;
                }

                courses[i] = newCourse;

                System.out.println("Course updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    static void deleteStudent() {

        System.out.print("Enter student name to delete: ");
        String name = sc.nextLine().trim();

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(name)) {

                for (int j = i; j < count - 1; j++) {
                    names[j] = names[j + 1];
                    courses[j] = courses[j + 1];
                }

                count--;

                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public static void main(String[] args) {

        int choice;

        do {
            menu();

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    add();
                    break;

                case 2:
                    list();
                    break;

                case 3:
                    search();
                    break;

                case 4:
                    countStudents();
                    break;

                case 5:
                    System.out.println("Program terminated!");
                    break;

                case 6:
                    updateCourse();
                    break;

                case 7:
                    deleteStudent();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
