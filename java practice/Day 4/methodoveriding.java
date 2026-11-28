public class methodoveriding {
    public static void main(String[] args) {
        Payment p = new Payment();
        p.payment();
        
        Cash c = new Cash();
        c.payment();
        
        Card card = new Card();
        card.payment();
    }
}
class Payment{
    void payment(){
        System.out.println("Payment done");
    }
}
class Cash extends Payment{
    void payment(){
        System.out.println("Payment done by cash");
    }
}
class Card extends Payment{
    void payment(){
        System.out.println("Payment done by card");
    }
}