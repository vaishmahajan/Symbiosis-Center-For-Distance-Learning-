import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int originalNum = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;          // get last digit
            reversed = reversed * 10 + digit; // build reversed number
            num /= 10;                     // remove last digit
        }

        if (originalNum == reversed) {
            System.out.println(originalNum + " is a palindrome number.");
        } else {
            System.out.println(originalNum + " is NOT a palindrome number.");
        }

        sc.close();
    }
}
