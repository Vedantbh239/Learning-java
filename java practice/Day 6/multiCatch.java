public class multiCatch {
    public static void main(String[] args) {
        try {
            int[] values = {10, 0};

            System.out.println(values[0]);
            System.out.println(values[0] / values[1]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Array Position");

        } catch (ArithmeticException e) {
            System.out.println(e);

        } catch (Exception e) {
            System.out.println("Some Other Problem Occurred");
        }
    }
}