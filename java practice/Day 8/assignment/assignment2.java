
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

class Student {

    int studentId;
    String name;
    String email;
    String course;

    Student(int studentId, String name, String email, String course) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("-------------------");
    }
}

public class assignment2 {

    static ArrayList<Student> students = new ArrayList<>();

    static HashSet<String> emails = new HashSet<>();

    static HashMap<Integer, Student> studentMap = new HashMap<>();

    static HashMap<String, Integer> courseCount = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    static void menu() {
        System.out.println("\n===== COURSE ENROLMENT REGISTRY =====");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Total Student Count");
        System.out.println("5. Course-wise Count");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (studentMap.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        if (emails.contains(email.toLowerCase())) {
            System.out.println("Email already exists!");
            return;
        }

        System.out.print("Enter Course: ");
        String course = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
            System.out.println("Fields cannot be blank!");
            return;
        }

        Student s = new Student(id, name, email, course);

        students.add(s);
        emails.add(email.toLowerCase());
        studentMap.put(id, s);

        courseCount.put(course,
            courseCount.getOrDefault(course, 0) + 1);

        System.out.println("Student added successfully!");
    }

    static void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = studentMap.get(id);

        if (s != null) {
            System.out.println("Student Found!");
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    static void countStudents() {
        System.out.println("Total Students: " + students.size());
    }

    static void courseWiseCount() {

        if (courseCount.isEmpty()) {
            System.out.println("No courses available!");
            return;
        }

        System.out.println("\n--- Course Wise Count ---");

        for (String course : courseCount.keySet()) {
            System.out.println(course + ": " + courseCount.get(course));
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            menu();

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    listStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    countStudents();
                    break;

                case 5:
                    courseWiseCount();
                    break;

                case 6:
                    System.out.println("Program terminated!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
