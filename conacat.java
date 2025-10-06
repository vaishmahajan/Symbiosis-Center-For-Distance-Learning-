import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input strings
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // 1. Find length of string
        System.out.println("Length of first string: " + str1.length());
        System.out.println("Length of second string: " + str2.length());

        // 2. Concatenate strings
        String concatenated = str1 + str2; // using +
        System.out.println("Concatenated string: " + concatenated);

        // Alternative using concat()
        String concatenated2 = str1.concat(str2);
        System.out.println("Concatenated string using concat(): " + concatenated2);

        // 3. Replace characters or substrings
        System.out.print("Enter character/substring to replace in first string: ");
        String oldStr = sc.nextLine();

        System.out.print("Enter new character/substring: ");
