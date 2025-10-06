public class PrintAlphabets {
    public static void main(String[] args) {
        System.out.println("Alphabets from A to Z:");

        // Loop from 'A' to 'Z'
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.print(ch + " ");
        }

        System.out.println("\n\nAlphabets from a to z:");

        // Loop from 'a' to 'z'
        for (char ch = 'a'; ch <= 'z'; ch++) {
            System.out.print(ch + " ");
        }
    }
}
