// 1. Superclass (Parent Class)
class Animal {
    // Method to be overridden
    public void makeSound() {
        System.out.println("The animal makes a generic sound.");
    }
}

// 2. Subclass (Child Class)
class Dog extends Animal {
    // @Override annotation is optional but highly recommended!
    // It tells the compiler this method is intended to override a superclass method.
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof! Woof!");
    }
    
    // Subclass-specific method
    public void fetch() {
        System.out.println("The dog is fetching.");
    }
}

public class MethodOverridingExample {
    public static void main(String[] args) {
        
        // Creating objects of both classes
        Animal genericAnimal = new Animal();
        Dog myDog = new Dog();
        
        // --- Demonstration of Method Overriding ---
        
        System.out.println("--- Calling methods directly ---");
        genericAnimal.makeSound(); // Calls Animal's makeSound()
        myDog.makeSound();         // Calls Dog's overridden makeSound()
        
        // --- Demonstration of Polymorphism ---
        
        // This is where overriding is most powerful.
        // The object is declared as the Animal type but instantiated as a Dog.
        Animal polymorphicAnimal = new Dog();
        
        System.out.println("\n--- Calling method through Superclass reference (Polymorphism) ---");
        polymorphicAnimal.makeSound(); // Calls Dog's makeSound() at runtime!
                                       // This is the core of dynamic method dispatch.
        
        // polymorphicAnimal.fetch(); // ERROR: The compiler only sees the Animal reference, 
                                     // which does not have a fetch() method.
    }
}