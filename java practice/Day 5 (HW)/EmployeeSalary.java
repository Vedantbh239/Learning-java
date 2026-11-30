
public class EmployeeSalary {
public static void main(String[] args){
 Employee E=new Employee("Vedant",101,150000,20000);
 E.Display();
 E.Displayadd();
}
}
class Employee{
    String name;
    int id;
    int basicSalary;
    int bonus;
    int total;
    public Employee(String name, int id, int basicSalary,int bonus) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
        this.bonus=bonus;
    }
    void Display(){
        System.out.println("Employee name:"+name+"\nEmployee id:"+id+"\nBasic Salary:"+basicSalary+"\nBonus:"+bonus);
    }
    void Displayadd(){
        this.total=this.bonus+this.basicSalary;
        System.out.println("Salary after bonus:"+total);
    }
}