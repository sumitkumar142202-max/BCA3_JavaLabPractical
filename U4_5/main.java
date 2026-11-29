// U4.5
public class Main {
    public static void main(String[] args) {
        MyThread43 t1 = new MyThread43();
        MyThread43 t2 = new MyThread43();
        t1.start();
        try {
            t1.join();
        } catch (Exception e) {
            System.out.println(e);
        }
        t2.start();
    }
}
 
class MyThread43 extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " : " + i);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
