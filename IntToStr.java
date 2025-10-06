public class IntegerToStringConversion {

    public static void main(String[] args) {
        int myInt = 456;

        // Method 1: String.valueOf()
        String strValue = String.valueOf(myInt);
        System.out.println("Using valueOf(): " + strValue);

        // Method 2: Integer.toString()
        String strToString = Integer.toString(myInt);
        System.out.println("Using toString(): " + strToString);

        // Method 3: Concatenation
        String strConcatenation = myInt + "";
        System.out.println("Using Concatenation: " + strConcatenation);
    }
}