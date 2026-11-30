
public class tryCatch {
public static void main(String[] args) {
    try {
        int a[] ={10,2,35};
        System.out.println(a[4]+"no:");
    } catch (Exception e) {
        System.out.println("Something went wrong");
    }
     try {
        int b =10/0;
        System.out.println("\noutput:"+b);
   } catch (Exception e) {
        System.out.println("\nCannot divide by 0");
    }
   
}    
}
