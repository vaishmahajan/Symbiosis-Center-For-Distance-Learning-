import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexChecker {

    public static boolean isValidEmail(String email) {
        // Regex for a common email format
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";

        // 1. Compile the regex string into a Pattern object
        Pattern pattern = Pattern.compile(emailRegex);

        // 2. Create a Matcher object for the input string
        Matcher matcher = pattern.matcher(email);

        // 3. Use the matches() method to check if the entire string matches the pattern
        return matcher.matches();
    }

    public static void main(String[] args) {
        String email1 = "test.user@example.com";
        String email2 = "invalid-email@";

        System.out.println("Email 1 (" + email1 + ") is valid: " + isValidEmail(email1));
        System.out.println("Email 2 (" + email2 + ") is valid: " + isValidEmail(email2));
    }
}