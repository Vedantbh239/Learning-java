// Create Vehicle with brand and speed.
//  Derive Car with seats and Bike with engineCC. 
// Override displayDetails() in both child classes and display common and specialized details

public class VehicleManagement {
    public static void main(String[] args) {

        Vehicle V = new Vehicle("BMW", 200);
        V.displayDetails();

        Car C = new Car("BMW E20", 250, "Electric", 4);
        C.displayDetails();

        Bike B = new Bike("Bullet", 120, 350, "E20");
        B.displayDetails();
    }
}

class Vehicle {
    String name;
    int speed;

    Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    void displayDetails() {
        System.out.println("\nBrand Name : " + name);
        System.out.println("Speed : " + speed + " km/h");
    }
}

class Car extends Vehicle {
    int seats;
    String type;

    Car(String name, int speed, String type, int seats) {
        super(name, speed);
        this.type = type;
        this.seats = seats;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Seats : " + seats);
        System.out.println("Type : " + type);
    }
}

class Bike extends Vehicle {
    int engineCC;
    String type;

    Bike(String name, int speed, int engineCC, String type) {
        super(name, speed);
        this.engineCC = engineCC;
        this.type = type;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Engine CC : " + engineCC);
        System.out.println("Type : " + type);
    }
}
