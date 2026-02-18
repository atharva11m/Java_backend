import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteDemo {
    public static void main(String[] args) throws Exception {
        String email="rama@gmail.com";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","Root@11");
        PreparedStatement ps=con.prepareStatement("delete from register where email=?");
        ps.setString(1,email);
        int num=ps.executeUpdate();
        if(num>0){
            System.out.println("Deletion Success");
        }
        else{
            System.out.println("Deletion Failed");
        }

    }
}
