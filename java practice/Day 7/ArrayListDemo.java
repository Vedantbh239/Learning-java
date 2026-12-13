import java.util.ArrayList;
import java.util.List;
public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Vedant");
        names.add("Deepesh");
        names.add("Keton");
        names.add("Keton");//Duplicate name is allowed in ArrayList
        System.out.println(names);
        System.out.println("First Name: "+names.get(0));
        System.out.println("Size:" +names.size());
        names.set(0, "Nishant"); // Replace the first name with "Alice"
        names.remove("Keton"); // Remove "Keton" from the list
        System.out.println(names);
        System.out.println("Has Deepesh:"+names.contains("Deepesh"));
    }
}
