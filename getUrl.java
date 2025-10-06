import java.net.URL;
import java.net.MalformedURLException;

public class URLGetter {

    public static void main(String[] args) {
        String urlString = "https://www.example.com:8080/path/to/resource?query=value#section";
        
        try {
            // 1. Create the URL object
            URL siteURL = new URL(urlString);

            // 2. Get the full URL string
            String fullURL = siteURL.toString();
            
            System.out.println("Full URL: " + fullURL);

        } catch (MalformedURLException e) {
            // This exception is thrown if the URL string is not valid (e.g., missing protocol)
            System.err.println("Error: The provided URL string is malformed.");
            e.printStackTrace();
        }
    }
}