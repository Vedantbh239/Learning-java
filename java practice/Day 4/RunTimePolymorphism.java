class Animal{
    void sound(){
        System.out.println("Animal sound");
    }
}
class dog extends Animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends Animal{
    void sound(){
        System.out.println("Cat meows");
    }
}
public class RunTimePolymorphism {
    public static void main(String[] args) {
        Animal a1=new  dog(); 
        Animal a2=new cat();
        a1.sound();
        a2.sound();
    
    }
    
}
