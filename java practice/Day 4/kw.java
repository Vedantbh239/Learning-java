public class kw {
public static void main(String[] args) {
    derived obj =new derived(10,20,30,40);
    obj.display();
}    
}
class base{
int a,b;
    base(){
 System.err.println("This is Default Base Constructor");
}
base(int a,int b){
System.out.println("This is Paramaterized Base");
}void display(){
System.out.println("Inside Base display");
}
}
class derived extends base{
 derived(int x,int y, int a,int b) {
    super(a, b);
 System.out.println("Inside derived parameter");
}derived(){
 System.err.println("This is Default Derived Constructor");
}

void display(){
    super.display();
System.out.println("Inside derived display");
}

}

