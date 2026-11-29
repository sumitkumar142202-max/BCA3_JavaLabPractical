/ U5.4
import java.sql.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "password");
        Statement st = con.createStatement();
        int i = st.executeUpdate("delete from student where id=1");
        System.out.println(i + " record deleted");
        con.close();
    }
}
 
