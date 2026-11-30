public class Throw {
    public static void main(String[] args) {
        int age=15;
        if(age<18){
            System.out.println("\n");
            throw new IllegalArgumentException("Age must be 18 or greater than 18");
        }
    }
}
