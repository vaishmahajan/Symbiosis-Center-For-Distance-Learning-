public class MethodExample {
    public static void main(String[] args) {
        String text = "   JAVA Programming   ";

        System.out.println("Original: \"" + text + "\"");

        String cleanedText = processString(text);
        System.out.println("Processed: \"" + cleanedText + "\"");
    }

    // Method to trim and convert string to lowercase
    public static String processString(String str) {
        return str.trim().toLowerCase();
    }
}
