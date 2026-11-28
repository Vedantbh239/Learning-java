//Create a Person class ,employee,manager classes Store common and Specific information and display 

public class inheritMultilevel {
    public static void main(String[] args) {

        Person p = new Person("Vedant Bhoir");
        p.display();

        Employee e = new Employee("Vedant Bhoir", "Microsoft");
        e.display();

        Manager m = new Manager("Vedant Bhoir", "Microsoft", "Mahesh Bhoir");
        m.display();
    }
}

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Person name is: " + name);
    }
}

class Employee extends Person {
    String company;

    Employee(String name, String company) {
        super(name);
        this.company = company;
    }

    @Override
    void display() {
        System.out.println("\nEmployee works at: " + company);
        super.display();
    }
}

class Manager extends Employee {
    String managerName;

    Manager(String name, String company, String managerName) {
        super(name, company);
        this.managerName = managerName;
    }

    @Override
    void display() {
        System.out.println("\nManager name is: " + managerName);
        super.display();
    }
}
