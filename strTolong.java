public class StringToNumericConverter {

    public static void main(String[] args) {
        String strLong = "9999999999";
        String strFloat = "50.75";
        String strDouble = "12345.6789";
        String invalidStr = "123a45"; // Will cause a NumberFormatException
        
        // 1. String to long
        convertStringToLong(strLong);

        // 2. String to float
        convertStringToFloat(strFloat);
        
        // 3. String to double
        convertStringToDouble(strDouble);

        // Demonstrate error handling
        convertStringToLong(invalidStr);
    }

    private static void convertStringToLong(String s) {
        try {
            long result = Long.parseLong(s);
            System.out.println("String '" + s + "' converted to long: " + result);
        } catch (NumberFormatException e) {
            System.err.println("❌ ERROR: Cannot convert '" + s + "' to long. Invalid format.");
        }
    }

    private static void convertStringToFloat(String s) {
        try {
            float result = Float.parseFloat(s);
            System.out.println("String '" + s + "' converted to float: " + result);
        } catch (NumberFormatException e) {
            System.err.println("❌ ERROR: Cannot convert '" + s + "' to float. Invalid format.");
        }
    }
    
    private static void convertStringToDouble(String s) {
        try {
            double result = Double.parseDouble(s);
            System.out.println("String '" + s + "' converted to double: " + result);
        } catch (NumberFormatException e) {
            System.err.println("❌ ERROR: Cannot convert '" + s + "' to double. Invalid format.");
        }
    }
}