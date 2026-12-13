public class StaticDemo {
public static void main(String[] args) {
    Student.showInstitute();
    Student a= new Student(101);
    Student b= new Student(102);
    System.out.println("Roll No of a: " + a.rollNo);
    System.out.println("Roll No of b: " + b.rollNo);
    System.out.println("a.institute:" + a.institute);
    System.out.println("b.institute:" + b.institute);
}
}
class Student{
    static String institute = "ABC Institute";
    int rollNo;
    Student(int rollNo){
        this.rollNo = rollNo;
    }
    static void showInstitute() {
        System.out.println("This is a static method.");
    }
}
