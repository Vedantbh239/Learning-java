import java.util.Scanner;
public class problem2 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter trainer name: ");
    String name = sc.nextLine();
    System.out.print("Enter base salary: ");
    int base_salary = sc.nextInt();
    System.out.print("Enter working days: ");
    int working_days = sc.nextInt();
    System.out.print("Enter days present: ");
    int days_present = sc.nextInt();
    System.out.print("Enter approved leaves: ");
    int approved_leaves = sc.nextInt();
    trainer t = new trainer(name, base_salary, working_days, days_present, approved_leaves);
    t.displayDetails();
}    
}
class trainer{
    String name;
    int base_salary;
    int working_days;
    int days_present;
    int approved_leaves;
    int payable_days;
    int daily_rate;
    int attendance_penalty;

    public trainer(String name, int base_salary, int working_days, int days_present, int approved_leaves) {
        this.name = name;
        this.base_salary = base_salary;
        this.working_days = working_days;
        this.days_present = days_present;
        this.approved_leaves = approved_leaves;
    }

    void displayDetails() {

        System.out.println("---------------------TRAINER DETAILS-----------------------------");
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + base_salary);
        System.out.println("Working Days: " + working_days);
        System.out.println("Days Present: " + days_present);
        System.out.println("Approved Leaves: " + approved_leaves);
        if(days_present > working_days) {
            System.out.println("Error: Days present cannot be greater than working days.");
            return;
        }else if(days_present < 0) {
            System.out.println("Error: Days present cannot be negative.");
            return;
        }
        else if(days_present+approved_leaves > working_days) {
            System.out.println("Error: Total of days present and approved leaves cannot exceed working days.");
            return;
        }else{
            System.out.println("All details are valid.");
        }
          System.out.println("Total Payable Days: " +(payable_days= (days_present + approved_leaves)));
        if (payable_days > (0.75 * working_days)) {
            System.out.println("Eligible for full salary.");}
            else{
                System.out.println("attandace penalty applied: 2% of base salary"+(attendance_penalty= (int)(base_salary * 0.02)));
            }
        System.out.println("Daily rate :" + (double)(base_salary / working_days));        
        
        if (payable_days > (0.75 * working_days)) {
           System.out.println("Final payable salary: " +base_salary);
        } else {
            System.out.println("Gross payable:" + (double)(base_salary / working_days) * payable_days);
           System.out.println("Final payable salary: " + (double)((base_salary / working_days) * payable_days - attendance_penalty));}
        }
        

    }

