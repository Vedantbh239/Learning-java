public class Studentinherit {
public static void main(String[] args) {
    student obj=new student(10, "Computer");
    obj.display();
}    
}
class person{
    String name ="Vedant";
    int age=21;

}
class student extends person{
int rollno;
String branch;
   student(int rollno,String branch) {
    this.rollno=rollno;
    this.branch=branch;
    }
void display(){
    System.out.println("name:"+super.name+"\nAge:"+age+"\nrollno:"+rollno+"\nbranch:"+branch);
}
}
