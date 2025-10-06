public class StaticBlockExample {
    static int data;

    // Static block
    static {
        System.out.println("Static block executed.");
        data = 50; // initializing static variable
    }

    public static void main(String[] args) {
        System.out.println("Main method started.");
        System.out.println("Value of data: " + data);
    }
}

