//Problem statement: Create a Student class with roll number, name and marks in three subjects. Add methods to set details, calculate total, calculate percentage and display the student's information. Create two Student objects.
public class StudentManagement{
public static void main(){
    Student S =new Student("Vedant Bhoir", 8, 18, 20, 20);
    S.displayDetails();
    S.calculateTotal();
    S.calculatePercentage();
}
}
class Student{
    String name;    int rollNumber;
    double marks1;    double marks2;    double marks3;
    Student(String name ,int rollNumber, double marks1, double marks2, double marks3){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }
    void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks in Subject 1: " + marks1);
        System.out.println("Marks in Subject 2: " + marks2);
        System.out.println("Marks in Subject 3: " + marks3);
    }
    void calculateTotal(){
        double total = marks1 + marks2 + marks3;
        System.out.println("Total Marks: " + total);
    }
    void calculatePercentage(){
        double percentage = ((marks1 + marks2 + marks3) / 60)*100;
        System.out.println("Percentage: " + percentage);
    }

}