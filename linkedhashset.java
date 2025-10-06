import java.util.LinkedHashSet;
import java.util.Set; // Use the Set interface for declaration

public class LinkedHashSetExample {

    public static void main(String[] args) {
        
        // 1. Creation: Declare using the Set interface and instantiate LinkedHashSet
        // It holds unique elements while maintaining insertion order.
        Set<String> foodItems = new LinkedHashSet<>();
        
        System.out.println("Initial LinkedHashSet created.");

        // --- 2. Adding Elements ---
        
        foodItems.add("Pizza");
        foodItems.add("Salad");
        foodItems.add("Burger");
        
        // Adding a duplicate element (it will be ignored)
        boolean addedDuplicate = foodItems.add("Pizza"); 
        
        foodItems.add("Taco");

        System.out.println("\nSet after additions (Insertion Order Maintained): " + foodItems);
        System.out.println("Was duplicate 'Pizza' added? " + addedDuplicate); // Output: false

        // --- 3. Removing Elements ---
        
        foodItems.remove("Salad");
        System.out.println("Set after removing 'Salad': " + foodItems);

        // --- 4. Iterating (Demonstrating Order) ---
        
        System.out.println("\n--- Iterating to confirm insertion order ---");
        // The elements will be iterated in the exact order they were added: 
        // Pizza, Burger, Taco (since Salad was removed)
        for (String item : foodItems) {
            System.out.println("Item: " + item);
        }

        // --- 5. Size and Presence Check ---
        
        System.out.println("\nCurrent size: " + foodItems.size());
        System.out.println("Does it contain 'Burger'? " + foodItems.contains("Burger")); 
        
        // --- 6. Clearing ---
        foodItems.clear();
        System.out.println("Set after clearing: " + foodItems);
    }
}
