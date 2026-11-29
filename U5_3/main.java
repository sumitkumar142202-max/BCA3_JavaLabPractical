// U5.3
import java.sql.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "password");
        Statement st = con.createStatement();
        int i = st.executeUpdate("update student set marks=90 where id=1");
        System.out.println(i + " record updated");
        con.close();
    }
}
 
