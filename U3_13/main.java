// U3.13
public class Main {
    public static void main(String[] args) {
        Test34 t = new Test34();
        t.print();
    }
}
 
class Outer34 {
    interface Msg {
        void print();
    }
}
 
class Test34 implements Outer34.Msg {
    public void print() {
        System.out.println("Nested interface method");
    }
}
