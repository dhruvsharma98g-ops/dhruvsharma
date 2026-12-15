interface Printable {
    void print();
}
interface Scannable{
    void scan();
}
class MultiFunctionPrinter implements Printable , Scannable {
    public void print() {
        System.out.println("MFP is printing . ");
    }
    public void scan() {
        System.out.println("MFP is scanning . ");
    }
}
class BasicPrinter implements Printable {
     public void print() {
        System.out.println("basic printer is printing . ");
    }
}
public class c4p4 {
    public static void main(String[] args) {
        MultiFunctionPrinter m = new MultiFunctionPrinter();
        m.print();
        m.scan();
       BasicPrinter b = new BasicPrinter();
       b.print();
    }
}