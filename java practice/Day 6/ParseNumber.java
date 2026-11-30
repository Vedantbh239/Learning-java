public class ParseNumber {
    public static void main(String[] args) {
        String input ="12A";
        try{
            int number = Integer.parseInt(input);
            System.out.println("Number is: "+number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.Please provide only digits");
        }finally{
            System.out.println("Input parsing completed");
        }
    }

}
