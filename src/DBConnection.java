import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    // Connection details
    private static final String URL = 
        "jdbc:sqlserver://localhost:1433;"
        + "databaseName=HospitalManagementSystem;"
        + "encrypt=false;"
        + "trustServerCertificate=true;";
    
    private static final String USER = "sa";
    private static final String PASSWORD = "YOUR_PASSWORD_HERE";
    
    // Method to get connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
