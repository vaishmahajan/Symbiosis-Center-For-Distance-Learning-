import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertDataJDBC {

    // Connection details
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/mydatabase";
    private static final String USER = "root";
    private static final String PASS = "my_secret_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver"; // Adjust for your database

    public static void main(String[] args) {
        
        // Data to be inserted
        String employeeName = "Alice Johnson";
        String employeePosition = "Software Engineer";
        int employeeSalary = 95000;
        
        // 1. SQL statement with placeholder '?'
        String insertSQL = "INSERT INTO employees (name, position, salary) VALUES (?, ?, ?)";

        // Use try-with-resources for automatic closing of Connection and PreparedStatement
        try {
            // Load the driver (optional in modern Java, but good practice)
            Class.forName(DRIVER_CLASS); 
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found. Please check your classpath.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS);
             PreparedStatement preparedStatement = conn.prepareStatement(insertSQL)) 
        {
            // 2. Set values for the placeholders (?)
            // The index starts at 1, corresponding to the position in the VALUES clause.
            preparedStatement.setString(1, employeeName);    // Sets the first '?' (name)
            preparedStatement.setString(2, employeePosition); // Sets the second '?' (position)
            preparedStatement.setInt(3, employeeSalary);     // Sets the third '?' (salary)

            // 3. Execute the statement
            int rowsAffected = preparedStatement.executeUpdate();

            // 4. Check the result
            if (rowsAffected > 0) {
                System.out.println("✅ Data inserted successfully! Rows affected: " + rowsAffected);
            } else {
                System.out.println("❌ Data insertion failed. Rows affected: " + rowsAffected);
            }

        } catch (SQLException e) {
            System.err.println("A database error occurred during insertion.");
            e.printStackTrace();
        }
    }
}