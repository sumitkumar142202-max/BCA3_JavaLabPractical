// U3.17
import java.util.GregorianCalendar;
import java.util.Calendar;
public class Main {
    public static void main(String[] args) {
        GregorianCalendar g = new GregorianCalendar();
        System.out.println("Year: " + g.get(Calendar.YEAR));
        System.out.println("Month: " + (g.get(Calendar.MONTH) + 1));
        System.out.println("Day: " + g.get(Calendar.DAY_OF_MONTH));
        if (g.isLeapYear(g.get(Calendar.YEAR)))
            System.out.println("It is a leap year");
        else
            System.out.println("It is not a leap year");
    }
}
 
