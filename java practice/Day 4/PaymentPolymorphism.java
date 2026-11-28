class Payment{
    void pay(double amount){
        System.out.println("Generic Payment: "+amount);
    }
}
class CardPayment extends Payment{
    @Override 
    void pay(double amount){
System.out.println("Paid by card: "+amount);
    }
}
class UpiPayment extends Payment{
    @Override 
    void pay(double amount){
System.out.println("Paid by UPI: "+amount);
    }
}
public class PaymentPolymorphism {
 public static void main(String[] args) {
     Payment payment1=new CardPayment();
     payment1.pay(1500);
     Payment payment2=new UpiPayment();
     payment2.pay(2500);
 }
}
