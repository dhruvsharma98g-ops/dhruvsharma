 class BankAccount {

    private int id;
    private String name;
    private double salary;
    public BankAccount(int i , String n , double s ) {
        id = i;
        name = n;
        salary = s;
    }
      public void grossSalary() {
          double HRA = (0.2)*salary;
          double DA = (0.1)*salary;
          double bonus = (0.05)*salary;
          double gross = HRA + DA +bonus;
           System.out.println("ID  : " + id + "  Salary : " + salary  );
          
      }
  
       public void display() {
           System.out.println("Employee id  : " + id );
           System.out.println("Employee name  : " + name );
           System.out.println("Employee salary  : " + salary );
       }
    
    
}
public class c2p3 {
    public static void main(String[] args) {
        BankAccount a = new BankAccount(101 , "Reedima" , 60000);
        a.display();
        a.grossSalary();
    }
}