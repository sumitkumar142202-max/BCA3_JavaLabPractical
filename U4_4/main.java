// U4.4
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        MyThread42 t1 = new MyThread42(c);
        MyThread42 t2 = new MyThread42(c);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final count = " + c.count);
    }
}
 
class Counter {
    int count = 0;
    synchronized void increment() {
        count++;
    }
}
 
class MyThread42 extends Thread {
    Counter c;
    MyThread42(Counter c) {
        this.c = c;
    }
    public void run() {
        for (int i = 0; i < 1000; i++) {
            c.increment();
        }
    }
}
 
