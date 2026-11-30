public class Finally {

    public static void main(String[] args) {
        try {
          int a=10/0;
          System.out.println("Opening operation");
            System.out.println("a:"+a);

            int answer = 10 / 2;
            System.out.println(answer);
           

        } catch (ArithmeticException e) {
            System.out.println("Calculation failed");

        } finally {
            System.out.println("Cleanup step");
        }
    }
}    
