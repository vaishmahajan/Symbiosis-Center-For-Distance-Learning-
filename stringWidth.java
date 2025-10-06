import java.util.Scanner;

public class StringWidthPadding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter total width: ");
        int width = sc.nextInt();

        System.out.print("Enter padding character: ");
        char padChar = sc.next().charAt(0);

        String paddedString = padString(str, width, padChar);

        System.out.println("Padded String: \"" + paddedString + "\"");

        sc.close();
    }

    public static String padString(String str, int width, char padChar) {
        StringBuilder sb = new StringBuilder(str);

        while (sb.length() < width) {
            sb.append(padChar); // add padding to right
        }

        return sb.toString();
    }
}
