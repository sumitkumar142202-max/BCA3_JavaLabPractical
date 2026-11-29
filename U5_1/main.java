// U5.1
import java.sql.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "password");
        Statement st = con.createStatement();
        int i = st.executeUpdate("insert into student values(1,'Rahul',85)");
        System.out.println(i + " record inserted");
        con.close();
    }
}
 
