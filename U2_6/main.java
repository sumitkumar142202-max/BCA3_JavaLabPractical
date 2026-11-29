// U2.6
public class Main {
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();
        c.msg();
        c.area();
        r.area();
    }
}
 
abstract class Shape {
    abstract void area();
    void msg() {
        System.out.println("This is shape");
    }
}
 
class Circle extends Shape {
    void area() {
        System.out.println("Area of circle = " + (3.14 * 5 * 5));
    }
}
 
class Rectangle extends Shape {
    void area() {
        System.out.println("Area of rectangle = " + (4 * 6));
    }
}
