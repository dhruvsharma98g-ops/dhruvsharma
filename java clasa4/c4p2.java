interface Payment {
    void make_payment(double amount);
    void generateReceipt();
}
class CreditCard implements Payment {
    double amount;
    public void make_payment(double amount) {
        System.out.println("Paid rs. " + amount + " " + "using credit card . ");
    }
    public void generateReceipt() {
        System.out.println("Payment successful using credit card . ");
    }
}
class UPI implements Payment {
    double amount;
    public void make_payment(double amount) {
        System.out.println("Paid rs. " +" " + amount + "using UPI pay . ");
    }
    public void generateReceipt () {
        System.out.println("Payment successful using UPI pay . ");
    }
}
public class c4p2{
    public static void main(String[] args) {
        Payment p;
        p = new CreditCard();
        p.make_payment(100);
        p.generateReceipt();
        p = new UPI();
        p.make_payment(70);
        p.generateReceipt();
        
    }
}