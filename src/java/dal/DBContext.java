package dal;
import java.sql.*;
public class DBContext {
    protected Connection conn;
    public DBContext(){
        try{
            String url = "jdbc:sqlserver://localhost:1433;databaseName=shopman_test02;trustServerCertificate=true;";
            String username = "sa";
            String password = "123";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(url, username, password);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
}
