import java.util.Scanner;
public class numValidator {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.print("Enter a no: ");
        int num=sc.nextInt();
        
        try {
          numbervalidator.validatenum(num);
        } catch (invalidnumException e) {
            System.out.println(e.getMessage());
        }
    }
}
class invalidnumException extends Exception{
 public invalidnumException(String message){
    super(message);
 }
}
class numbervalidator{
    static void validatenum(int num) throws invalidnumException{
    if (num<=0) {
        throw new invalidnumException("Number cannot be less than 0 or 0");
    } 
    System.out.println("number is valid:"+num);
    }
}