import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFileExample {
    public static void main(String[] args) {
        String filename = "output.txt";
        String data = "Hello, Java File I/O!\nThis is the second line of text.";
        
        // true in FileWriter enables appending mode (writes at the end of the file)
        // If true is omitted, the file will be overwritten.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, false))) {
            
            writer.write(data);
            
            System.out.println("✅ Successfully wrote data to " + filename);
            
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}