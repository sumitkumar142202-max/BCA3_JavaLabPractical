// U5.6
import java.sql.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "password");
        PreparedStatement ps = con.prepareStatement("select * from student where marks > ?");
        ps.setInt(1, 40);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
        }
        con.close();
    }
}
 
