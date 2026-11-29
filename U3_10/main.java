// U3.10
public class Main {
    public static void main(String[] args) {
        Outer31 o = new Outer31();
        Outer31.Inner i = o.new Inner();
        i.show();
    }
}
 
class Outer31 {
    int x = 10;
    class Inner {
        void show() {
            System.out.println("Inner class, x = " + x);
        }
    }
}
