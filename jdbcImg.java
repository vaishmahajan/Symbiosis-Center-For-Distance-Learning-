import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertImageJDBC {

    // 1. Database Connection Details (Adjust as necessary)
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/mydatabase";
    private static final String USER = "root";
    private static final String PASS = "my_secret_password";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver"; 

    public static void main(String[] args) {
        
        // Data to be inserted
        String productName = "Laptop Sticker";
        String imagePath = "C:\\path\\to\\your\\image.png"; // <-- Change this path!

        // SQL statement with placeholders
        String insertSQL = "INSERT INTO products (name, image_data) VALUES (?, ?)";

        // Load the driver
        try {
            Class.forName(DRIVER_CLASS); 
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found. Please check your classpath.");
            return;
        }

        // Use try-with-resources for automatic closing of Connection and FileStream
        File imageFile = new File(imagePath);

        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS);
             PreparedStatement preparedStatement = conn.prepareStatement(insertSQL);
             FileInputStream fis = new FileInputStream(imageFile)) 
        {
            
            // 2. Set non-binary parameter (Product Name)
            preparedStatement.setString(1, productName);    

            // 3. Set the binary stream for the BLOB column (Image Data)
            // setBinaryStream(parameterIndex, inputStream, length)
            preparedStatement.setBinaryStream(2, fis, (int) imageFile.length());

            // 4. Execute the statement
            int rowsAffected = preparedStatement.executeUpdate();

            // 5. Check the result
            if (rowsAffected > 0) {
                System.out.println("✅ Image and data inserted successfully into the database.");
            } else {
                System.out.println("❌ Data insertion failed.");
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: Image file not found at " + imagePath);
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("A database error occurred during insertion.");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("An I/O error occurred while reading the image file.");
            e.printStackTrace();
        }
    }
}