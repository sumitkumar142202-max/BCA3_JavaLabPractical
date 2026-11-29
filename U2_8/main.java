// U2.8
public class Main {
    public static void main(String[] args) {
        Demo18 d = new Demo18();
        d.print();
        d.show();
    }
}
 
interface Printable {
    void print();
}
 
interface Showable {
    void show();
}
 
class Demo18 implements Printable, Showable {
    public void print() {
        System.out.println("Hello from print");
    }
    public void show() {
        System.out.println("Hello from show");
    }
}
 
