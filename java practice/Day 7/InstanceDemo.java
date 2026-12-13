class Demo{
    static{
        System.out.println("1. Static Block");
    }

    Demo(){
        System.out.println("2. Constructor");
    }
}

public class InstanceDemo {
    public static void main(String[] args) {
        System.out.println("Main static");
        new Demo();
    }
}