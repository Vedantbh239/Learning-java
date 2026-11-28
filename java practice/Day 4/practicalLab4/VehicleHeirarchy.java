//create a vehicle class with brand and speed.Extend it with bike and car classes ,each with own method 
class Vehicle{
String brand="BMW";
int speed=200;
    void display(){
    System.out.println("Brand: "+brand+"\nspeed:"+speed);
}
}
class bike extends Vehicle{
String name;
int price;  
bike(int price,String name) {
        this.name=name;
        this.price=price;
    }void display(){
        System.out.println("Name of the bike: "+name+"\nPrice of bike: "+price);
        super.display();
    }

}
class car extends Vehicle{
String name;
int price;  
car (int price,String name) {
        this.name=name;
        this.price=price;
    }void display(){
        System.out.println("\nName of the car:"+name+"\nPrice of car: "+price);
        super.display();
    }

}

public class VehicleHeirarchy {
    public static void main(String[] args) {
        Vehicle obj=new bike(2500000, "BMWs1000rr");
        obj.display();
      obj=new car(9000000, "BMW m340i");
      obj.display();
    }
}
