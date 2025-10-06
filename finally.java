public class FinallyExample {
    public static void main(String[] args) {
        try {
            int data = 10 / 0; // will cause ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed.");
        }
        System.out.println("Program continues...");
    }
}
