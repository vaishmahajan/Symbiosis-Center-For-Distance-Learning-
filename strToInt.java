
public class StringToNumericConversion {

    public static void main(String[] args) {
        String strInt = "42";
        String strLong = "10000000000";
        String strFloat = "5.5f";
        String strDouble = "123.456";
        
        // --- Conversion ---
        
        try {
            int myInt = Integer.parseInt(strInt);
            System.out.println("String '" + strInt + "' converted to int: " + myInt);
            
            long myLong = Long.parseLong(strLong);
            System.out.println("String '" + strLong + "' converted to long: " + myLong);
            
            float myFloat = Float.parseFloat(strFloat);
            System.out.println("String '" + strFloat + "' converted to float: " + myFloat);
            
            double myDouble = Double.parseDouble(strDouble);
            System.out.println("String '" + strDouble + "' converted to double: " + myDouble);
            
        } catch (NumberFormatException e) {
            // CRITICAL: Always handle this exception!
            System.err.println("Error: Input string contained non-numeric data or was out of range.");
            e.printStackTrace();
        }
    }
}