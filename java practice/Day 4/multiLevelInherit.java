
public class multiLevelInherit {
    public static void main(String[] args) {
        
    }
}
class LivingThing{
void eat(){
    System.out.println("Living thing is eating");
}
    }

class Pet extends LivingThing{
    void sleep(){
        System.out.println("Pet is sleeping");
    }
}
class Dog extends Pet{
void bark(){
    System.out.println("Dog is barking");
}
}
