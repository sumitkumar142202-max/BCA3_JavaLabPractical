// U3.15
import java.util.Calendar;
public class Main {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        System.out.println("Year: " + c.get(Calendar.YEAR));
        System.out.println("Month: " + (c.get(Calendar.MONTH) + 1));
        System.out.println("Date: " + c.get(Calendar.DATE));
        System.out.println("Day of week: " + c.get(Calendar.DAY_OF_WEEK));
        System.out.println("Day of year: " + c.get(Calendar.DAY_OF_YEAR));
        System.out.println("Hour: " + c.get(Calendar.HOUR));
        System.out.println("Minute: " + c.get(Calendar.MINUTE));
        System.out.println("Second: " + c.get(Calendar.SECOND));
    }
}
 
