package util;

import java.sql.*;
import java.sql.Connection;

public class DatabaseUtil {
    private static final String url="jdbc:mysql://127.0.0.1:3306/SMARTCLINIC";
    private static final String user="root";
    private static final String password="Souvik@2002";

    public static Connection getConnection()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn=DriverManager.getConnection(url, user, password);
            return conn;
        }
        catch(ClassNotFoundException e)
        {
            System.out.println("Problem loading the device drivers:"+e.getMessage());
            return null;
        }
        catch(SQLException e)
        {
            System.out.println("Unable to connect the database:"+e.getMessage());
            return null;
        }
        
    }
}
