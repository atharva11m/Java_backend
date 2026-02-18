import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDemo {
    public static void main(String[] args) throws Exception{
        String city="Pusad";
        String email="rama@gmail.com";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","Root@11");
        PreparedStatement ps =con.prepareStatement("update register set city=? where email=?");
        ps.setString(1,city);
        ps.setString(2,email);
        int num=ps.executeUpdate();
        if(num>0){
            System.out.println("Success");
        }
        else{
            System.out.println("failed");
        }
    }
}
