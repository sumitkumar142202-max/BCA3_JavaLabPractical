// U3.11
public class Main {
    public static void main(String[] args) {
        Outer32.Inner i = new Outer32.Inner();
        i.show();
    }
}
 
class Outer32 {
    static int x = 20;
    static class Inner {
        void show() {
            System.out.println("Static inner class, x = " + x);
        }
    }
}
 
