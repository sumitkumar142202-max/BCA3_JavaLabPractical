// U3.16
import java.util.Calendar;
public class Main {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        System.out.println("Current date: " + c.getTime());
        c.add(Calendar.DATE, 10);
        System.out.println("After adding 10 days: " + c.getTime());
        c.add(Calendar.MONTH, 2);
        System.out.println("After adding 2 months: " + c.getTime());
        c.add(Calendar.DATE, -5);
        System.out.println("After subtracting 5 days: " + c.getTime());
        c.add(Calendar.MONTH, -3);
        System.out.println("After subtracting 3 months: " + c.getTime());
    }
}
 
