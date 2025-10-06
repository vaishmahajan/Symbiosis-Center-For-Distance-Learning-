import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnector {

    // 1. Connection Details
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/mydatabase";
    private static final String USER = "root";
    private static final String PASS = "my_secret_password";
    
    // NOTE: For MySQL 8+, the driver class name is com.mysql.cj.jdbc.Driver
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        
        // 2. Load the Driver (Handles ClassNotFoundException)
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found. Check your classpath.");
            e.printStackTrace();
            return; // Exit if driver not found
        }
        
        // 3 & 4. Establish Connection and Execute Query
        // The try-with-resources statement automatically closes the resources (Connection, Statement, ResultSet)
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT employee_id, name, position FROM employees")) 
        {
            System.out.println("Successfully connected to the database!");
            
            // 4b. Process the ResultSet
            while (rs.next()) {
                // Retrieve data by column name or index
                int id = rs.getInt("employee_id");
                String name = rs.getString("name");
                String position = rs.getString("position");
                
                System.out.printf("ID: %d, Name: %s, Position: %s%n", id, name, position);
            }

        } catch (SQLException e) {
            // 5. Handle SQL errors
            System.err.println("A database error occurred.");
            e.printStackTrace();
        }
    }
}