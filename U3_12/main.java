// U3.12
public class Main {
    public static void main(String[] args) {
        Outer33 o = new Outer33();
        o.display();
    }
}
 
class Outer33 {
    void display() {
        int y = 30;
        class Local {
            void show() {
                System.out.println("Local inner class, y = " + y);
            }
        }
        Local l = new Local();
        l.show();
    }
}
 
