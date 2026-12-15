interface Drawable{
    void draw();
}
abstract class Shape {
    abstract double CalculateArea();
    void display() {
        System.out.println("Area : " + CalculateArea() );
    }
}
class Circle extends Shape implements Drawable{
    double radius;
    Circle(double r) {
        radius = r;
    }
    double CalculateArea() {
        return 3.14*radius*radius;
    }
    public void draw() {
         System.out.println("Drawing a circle . ");
    }
}
class Rectangle extends Shape implements Drawable{
    double length;
    double breadth;
    Rectangle(double l , double b) {
        length = l;
        breadth = b;
    }
    double CalculateArea() {
        return length*breadth;
    }
    public void draw() {
         System.out.println("Drawing a Rectangle . ");
    }
}
public class c4p3 {
    public static void main(String[] args) {
        Circle c = new Circle(4);
        c.CalculateArea();
        c.display();
        c.draw();
       Rectangle r = new Rectangle(5 , 7);
        r.CalculateArea();
        r.display();
        r.draw();
        
    }
}