// U3.14
import java.util.Date;
import java.text.SimpleDateFormat;
public class Main {
    public static void main(String[] args) {
        Date d = new Date();
        SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat f2 = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        SimpleDateFormat f3 = new SimpleDateFormat("EEEE, dd MMMM yyyy");
        System.out.println("Default: " + d);
        System.out.println(f1.format(d));
        System.out.println(f2.format(d));
        System.out.println(f3.format(d));
    }
}
 
