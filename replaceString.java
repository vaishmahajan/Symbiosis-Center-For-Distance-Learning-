import java.util.Scanner;

public class IndexOfExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter a character or substring to find: ");
        String search = sc.nextLine();

        // If user enters only one character
        if (search.length() == 1) {
            char ch = search.charAt(0);
            int index = str.indexOf(ch);

            if (index != -1) {
                System.out.println("Character '" + ch + "' found at index: " + index);
            } else {
                System.out.println("Character '" + ch + "' not found.");
            }
        } else { // substring
            int index = str.indexOf(search);

            if (index != -1) {
                System.out.println("Substring \"" + search + "\" found at index: " + index);
            } else {
                System.out.println("Substring \"" + search + "\" not found.");
            }
        }

        sc.close();
    }
}
