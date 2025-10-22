package peaksoft.config;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConfig {


    public static Connection getConnection() {
        Connection connection = null;
        try{
             connection =DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/java17",
                    "postgres",
                    "1234");
            System.out.println("Successfully connected to Database");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

        return connection;
    }
}
