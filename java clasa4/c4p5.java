class Box<T> {
    T value;
     Box (T v) {
         value = v;
     } 
     void setvalue(T v) {
         value = v;
     }
     T getvalue() {
         return value;
     }
}
public class c4p5{
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>(4);
         Box<String> b2 = new Box<>("Reedima Sharma");
          Box<Double> b3 = new Box<>(101.5);
          System.out.println("Integer object : " + b1.getvalue());
          System.out.println("String object : " + b2.getvalue());
          System.out.println(" object : " + b3.getvalue());
    }
}