// U2.7
public class Main {
    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();
        System.out.println("SBI rate = " + b1.rate());
        System.out.println("HDFC rate = " + b2.rate());
    }
}
 
interface Bank {
    float rate();
}
 
class SBI implements Bank {
    public float rate() {
        return 7.5f;
    }
}
 
class HDFC implements Bank {
    public float rate() {
        return 8.1f;
    }
}
