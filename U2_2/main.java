// U2.2
public class Main {
    public static void main(String[] args) {
        C12 c = new C12();
        c.show();
        c.display();
    }
}
 
interface A12 {
    void show();
}
 
interface B12 extends A12 {
    void display();
}
 
class C12 implements B12 {
    public void show() {
        System.out.println("This is show method");
    }
    public void display() {
        System.out.println("This is display method");
    }
}
 
