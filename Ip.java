import java.net.InetAddress;
import java.net.UnknownHostException;

public class GetIPAddress {

    public static void main(String[] args) {
        try {
            // Get the local host InetAddress object
            InetAddress ipAddress = InetAddress.getLocalHost();

            System.out.println("Hostname: " + ipAddress.getHostName());
            // Get the IP address as a String
            System.out.println("IP Address (Local Host): " + ipAddress.getHostAddress());

        } catch (UnknownHostException e) {
            // This exception is thrown if the local host name could not be resolved into an address
            System.err.println("Could not find local host IP address.");
            e.printStackTrace();
        }
    }
}