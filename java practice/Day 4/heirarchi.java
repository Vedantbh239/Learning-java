
public class heirarchi {
    public static void main(String[] args) {
        
    }
}
class Shape{
    void describe(){
        System.out.println("I am a shape");
    }   
}

class Circle extends Shape{
    void drawCircle(){
        System.out.println("Drawing circle");
    }
}

class Rectangle extends Shape{
    void drawRectangle(){
        System.out.println("Drawing Rectangel");
    }
}
