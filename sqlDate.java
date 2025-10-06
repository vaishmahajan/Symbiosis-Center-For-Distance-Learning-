import java.sql.Date;
import java.time.LocalDate;

public class SQLDateExample {
    public static void main(String[] args) {
        LocalDate localDate = LocalDate.now(); // current date
        Date sqlDate = Date.valueOf(localDate); // convert to SQL date

        System.out.println("Local Date: " + localDate);
        System.out.println("SQL Date: " + sqlDate);
    }
}

