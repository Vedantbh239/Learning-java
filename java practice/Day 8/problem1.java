import java.util.Scanner;

public class problem1{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter your name: ");
       String name = sc.nextLine();
       System.out.print("Enter seat count: ");
       int seat_count = sc.nextInt();
       sc.nextLine(); 
       System.out.print("Ticket Price For Student 1200 per ticket\nTicket Price For Professional 2000 per ticket\n");
       System.out.print("Enter ticket category (Student/Professional): ");
       String ticket_category = sc.nextLine();
       System.out.print("Is it an early bird discount? (yes/no): ");
       String early_bird_discount = sc.nextLine();

     ticket ticket = new ticket(name, seat_count, ticket_category, early_bird_discount);
        ticket.displayDetails();
    }
}

class ticket {
    String name;
    int seat_count;
    String ticket_category;
   String early_bird_discount; 
   int cost;
   int discount;
   int discount2;
   int total_cost;

    public ticket(String name, int seat_count, String ticket_category, String early_bird_discount) {
        this.name = name;
        this.seat_count = seat_count;
        this.ticket_category = ticket_category;
        this.early_bird_discount = early_bird_discount;
    }
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Seat Count: " + seat_count);
        if (seat_count == 0) {
    System.out.println("Program terminated.");
    return;
}

if (seat_count < 1 || seat_count > 20) {
    System.out.println("Invalid seat count. It should be between 1 and 20.");
    return;
}
        
        if (ticket_category.equalsIgnoreCase("Student")) {
            System.out.println("Ticket Category: Student"+"\ncost is :"+(cost=1200*seat_count));
        } else if (ticket_category.equalsIgnoreCase("Professional")) {
            System.out.println("Ticket Category: Professional"+"cost is :"+(cost=2000*seat_count));
        } else {
            System.out.println("Ticket Category: Invalid");
        }
        if (early_bird_discount.equalsIgnoreCase("yes")) {
            System.out.println("Early Bird Discount: " + (discount2= (int)(cost * 0.1)));
        } else {
            System.out.println("Early Bird Discount: No");
        } if(seat_count>=5){
            System.out.println("Group Discount: " + (discount= (int)(cost * 0.05)));
        } else {
            System.out.println("Group Discount: No");
        }
        System.out.println("Total Cost: " + (total_cost=(cost -( discount+discount2))));
        System.out.println("Gst:" + (total_cost * 0.18));
        System.out.println("Final Cost: " + (total_cost + (total_cost * 0.18)));
        System.out.println("Thank you for your purchase!");

       
    }
}