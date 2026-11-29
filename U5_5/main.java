// U5.5
import java.sql.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "password");
        PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, marks);
        int i = ps.executeUpdate();
        System.out.println(i + " record inserted");
        con.close();
    }
}
 
