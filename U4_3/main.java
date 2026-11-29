// U4.3
public class Main {
    public static void main(String[] args) {
        MyThread41 t1 = new MyThread41();
        MyThread41 t2 = new MyThread41();
        t1.setName("First");
        t2.setName("Second");
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
    }
}
 
class MyThread41 extends Thread {
    public void run() {
        System.out.println("Running: " + getName() + " Priority: " + getPriority());
    }
}
 
