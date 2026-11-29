// U3.7
public class Main {
    static void check(int age) throws AgeException {
        if (age < 18)
            throw new AgeException("Age is less than 18");
        System.out.println("Age is valid");
    }
    public static void main(String[] args) {
        try {
            check(10);
        } catch (AgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}
 
class AgeException extends Exception {
    AgeException(String msg) {
        super(msg);
    }
}
 
