import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileExample {
    public static void main(String[] args) {
        String filename = "output.txt"; 

        // Use try-with-resources for automatic closing of BufferedReader and FileReader
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            
            String line;
            System.out.println("Reading data from " + filename + ":");
            
            // Loop until BufferedReader.readLine() returns null (end of file)
            while ((line = reader.readLine()) != null) {
                System.out.println("> " + line);
            }
            
            System.out.println("✅ Finished reading the file.");

        } catch (IOException e) {
            // Handles FileNotFoundException and other I/O errors
            System.err.println("An error occurred while reading the file. Make sure it exists.");
            e.printStackTrace();
        }
    }
}