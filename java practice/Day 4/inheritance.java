//Learning Inheritance
public class inheritance {
    public static void main(String[] args) {
        Derived obj=new Derived();
        int res=obj.num2;
        obj.fun();

        Base obj2=new Base();
        int res2=obj2.num2;
        
       
    }
}
class Base{
int num1=10;
int num2=20;
void display(){
    System.out.println("inside Display:");
}
void fun(){
    System.out.println("inside fun");
}
private void fun2(){
    System.out.println("Inside private");
}
}
class Derived extends Base{
int num3=30;
int num4=40;
private int num5=50;
} 