package EstablishJdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Test1 {
    public static void main(String[] args)throws Exception {
        Class.forName("org.postgresql.Driver");
        // Connection con= DriverManager.getConnection("jdbc:postgresql://localhost:5432/learpath");
        Connection con= DriverManager.getConnection("jdbc:postgresql://localhost:5432/learpath",
                                                    "postgres","argusadmin");
        Statement stm=con.createStatement();
        ResultSet rs=stm.executeQuery("select * from chapter");
        while(rs.next()){
            System.out.print(rs.getInt(1)+" ");
            System.out.println(rs.getString(2) +" ");
        }
    }
}
