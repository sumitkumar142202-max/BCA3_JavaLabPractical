// U5.7
import java.sql.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "password");
        PreparedStatement ps1 = con.prepareStatement("update student set marks=? where id=?");
        ps1.setInt(1, 95);
        ps1.setInt(2, 2);
        int i = ps1.executeUpdate();
        System.out.println(i + " record updated");
        PreparedStatement ps2 = con.prepareStatement("delete from student where id=?");
        ps2.setInt(1, 3);
        int j = ps2.executeUpdate();
        System.out.println(j + " record deleted");
        con.close();
    }
}
