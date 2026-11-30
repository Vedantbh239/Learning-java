
import java.util.Scanner;



class InvalidMarkException extends Exception{
    InvalidMarkException (String message){
        super(message);
    }}
 class markvalidation{
    static void verify(int marks) throws InvalidMarkException{
        if(marks<0 || marks>100){
                throw new InvalidMarkException("Enter valid marks between 0 to 100");
        }
        System.out.println("Marks Accepted");
    }
 }
public class MarksValidation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Eneter a no: ");
        int marks=sc.nextInt();
        try {
         markvalidation.verify(marks);
        } catch (InvalidMarkException e) {
            System.out.println(e.getMessage());

        }
    }
}
