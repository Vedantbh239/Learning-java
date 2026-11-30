import java.util.Scanner;
public class stringToint {    
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter a String to convert into Integer:");
      String input = sc.nextLine();
      sc.close();
        try {
            int number = Integer.parseInt(input);
            System.out.println("Number is: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please provide only digits");
        } finally {
            System.out.println("Input parsing completed");
        }
    }
}

