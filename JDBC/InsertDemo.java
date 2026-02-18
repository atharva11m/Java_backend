import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDemo {
    public static void main(String[] args) throws Exception {
        String name="Raj";
        String email="raj@gmail.com";
        String password="raj11";
        String city="Pune";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","Root@11");
        //PreparedStatement ps = con.prepareStatement("insert into register values('Atharva','atharva@gmail.com','atharva11m','Pusad' )");
        //PreparedStatement ps = con.prepareStatement("insert into register values('"+name+"','"+email+"','"+password+"','"+city+"' )");
        PreparedStatement ps=con.prepareStatement("insert into register values(?,?,?,?)");
        ps.setString(1,name);
        ps.setString(2,email);
        ps.setString(3,password);
        ps.setString(4,city);
        int i=ps.executeUpdate();
        if(i>0){
            System.out.println("Success");
        }
        else {
            System.out.println("FaileD");
        }
    }
}
