package EstablishJdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PreparedConnection1 {
    public static void main(String[] args)throws Exception {
        Class.forName("org.postgresql.Driver");
        Connection con= DriverManager.getConnection("jdbc:postgresql://localhost:5432/learpath",
                "postgres","argusadmin");
        PreparedStatement ps=con.prepareStatement("Select * from chapter where chap_id =?");
        int s =2;
        ps.setInt(1,s);
        ResultSet rs=ps.executeQuery();
        while(rs.next()){
            System.out.println(rs.getInt(1));
            System.out.println(rs.getString(2) +" ");
        }
    }
}
