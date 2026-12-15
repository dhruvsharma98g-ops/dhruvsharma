 class BankAccount {

    private int accno;
    private String name;
    private double balance;
    public BankAccount(int a , String n ) {
        accno = a;
        name = n;
        balance = 0;
    }
    public BankAccount(int a , String n , double b) {
        accno = a;
        name = n;
        if(b>0) {
            balance = b;
        }
        else {
            balance = 0;
        }
    }
    public void deposit(double amount) {
        if(amount> 0 ) {
            balance += amount;
        }
    }
     public void withdraw(double amount) {
     if(amount> 0 && amount <= balance) {
            balance -= amount;
        }
}
       public void display() {
           System.out.println("Account : " + accno + " | Balance : " + balance  );
       }
    
    
}
public class c2p2 {
    public static void main(String[] args) {
        BankAccount a1 = new  BankAccount (101 , "Reedima ");
        BankAccount b1 = new  BankAccount (102 , "Drishti " , 50000);
        a1.deposit(2000);
        b1.withdraw(1000);
        a1.display();
        b1.display();
    }
}