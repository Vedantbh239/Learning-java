//Create a class with overloaded add() methods for two integers ,threee integers and two double values.
class Overload {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
    
}
public class addOverloading {
    public static void main(String[] args) {
        Overload obj = new Overload();
        System.out.println("Sum of two integers: " + obj.add(10, 20));
        System.out.println("Sum of three integers: " + obj.add(10, 20, 30));
        System.out.println("Sum of two double values: " + obj.add(10.5, 20.5));
    }
}
