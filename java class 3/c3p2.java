class Calculator {

    void calculate(int a, int b) {
        System.out.println("int, int: " + (a + b));
    }

    void calculate(double a, double b) {
        System.out.println("double, double: " + (a + b));
    }

    void calculate(long a, long b) {
        System.out.println("long, long: " + (a + b));
    }

    void calculate(int a, double b) {
        System.out.println("int, double: " + (a + b));
    }}
    
    public class c3p2{
    public static void main(String[] args) {
        Calculator c = new Calculator();

        int i = 10;
        long l = 20L;
        float f = 5.5f;
        double d = 7.5; 
        c.calculate(i, i);      
        c.calculate(l, l);      
        c.calculate(d, d);       
        c.calculate(i, d);       
        c.calculate(i, f);      
        c.calculate(f, f);       
        c.calculate((long)i, l);      
        c.calculate(l, d);      
    }
}