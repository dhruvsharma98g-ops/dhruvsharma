abstract class Employee{
    String name;
    double id;
    Employee(String n , double i) {
        name = n;
        id = i;
    }
    abstract double CalculateSalary();
    void DisplayDetails() {
        System.out.println("Employee name is : " + name);
        System.out.println("Employee id is : " + id);
    }
}
class ContractEmployee extends Employee  {
    int hoursworked;
    double hourlyrate;
    ContractEmployee(String n , double i , int h , double r ) {
        super(n , i);
        hoursworked = h;
        hourlyrate = r;
        
    }
        double CalculateSalary() {
            return hoursworked*hourlyrate;
        } 
}
class PermanentEmployee extends Employee {
    double basicsalary;
    double hra;
    double da;
    PermanentEmployee(String n , int i , double bs , double hr , double d) {
        super(n,i);
        basicsalary = bs;
        hra = hr;
        da = d;
    }
        double CalculateSalary() {
          return basicsalary + hra + da;
        }
    
}
public class c4p1 {
    public static void main(String[] args) {
        PermanentEmployee p = new PermanentEmployee("Reedima Sharma " , 101 , 2000000 , 3000 ,500);
            p.DisplayDetails();
           System.out.println("Salary of permanent employee is : " + p.CalculateSalary());
           ContractEmployee c = new ContractEmployee("Richa Sharma " , 102 , 400 ,30);
            c.DisplayDetails();
           System.out.println("Salary of contract employee is : " + c.CalculateSalary());
        
    }
}