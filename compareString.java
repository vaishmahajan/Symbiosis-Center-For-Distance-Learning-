import java.util.Scanner;

public class CompareStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Compare using equals()
        if (str1.equals(str2)) {
            System.out.println("Strings are equal (content match).");
        } else {
            System.out.println("Strings are NOT equal.");
        }

        // Compare ignoring case
        if (str1.equalsIgnoreCase(str2)) {
            System.out.println("Strings are equal (case ignored).");
        } else {
            System.out.println("Strings are NOT equal even ignoring case.");
        }

        // Compare using ==
        if (str1 == str2) {
            System.out.println("Strings are the same reference (==).");
        } else {
            System.out.println("Strings are different references (==).");
        }

        sc.close();
    }
}
