public class WhileLoopExample {
    public static void main(String[] args) {
        int i = 0;

        while (i < 10) {
            i++; // increment first so we don’t get stuck in infinite loop

            if (i == 5) {
                System.out.println("Skipping number: " + i);
                continue; // skip when i == 5
            }

            if (i == 8) {
                System.out.println("Breaking the loop at number: " + i);
                break; // stop loop completely at i == 8
            }

            System.out.println("Number: " + i);
        }

        System.out.println("Loop ended!");
    }
}
