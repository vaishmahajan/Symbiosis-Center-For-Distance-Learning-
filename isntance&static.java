public class MethodDifference {
    static int staticVar = 10;     // Static variable
    int instanceVar = 20;          // Instance variable

    // Static method
    static void staticMethod() {
        System.out.println("Inside static method.");
        System.out.println("Static variable: " + staticVar);

        // Cannot directly access instance variable
        // System.out.println(instanceVar); // ❌ Error

        // To access instance variables, create object
        MethodDifference obj = new MethodDifference();
        System.out.println("Access instance variable from static method: " + obj.instanceVar);
    }

    // Instance method
    void instanceMethod() {
        System.out.println("Inside instance method.");
        System.out.println("Instance variable: " + instanceVar);
        System.out.println("Static variable: " + staticVar);

        // Can call static method directly
        staticMethod();
    }

    public static void main(String[] args) {
        System.out.println("Calling static method directly:");
        MethodDifference.staticMethod();

        System.out.println("\nCalling instance method:");
        MethodDifference obj = new MethodDifference();
        obj.instanceMethod();
    }
}
