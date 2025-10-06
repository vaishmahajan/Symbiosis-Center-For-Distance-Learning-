import java.util.HashSet;
import java.util.Set; // Optional: Recommended to program against the interface

public class HashSetExample {

    public static void main(String[] args) {
        
        // 1. Creation: Create a HashSet to hold String objects
        // Programming to the interface (Set) is considered best practice.
        Set<String> uniqueColors = new HashSet<>();
        System.out.println("Initial HashSet: " + uniqueColors);

        // --- 2. Adding Elements (Uniqueness Check) ---
        
        // Elements are added successfully
        uniqueColors.add("Red");
        uniqueColors.add("Green");
        uniqueColors.add("Blue");
        uniqueColors.add("Yellow");
        
        // This element is a duplicate and will be ignored by the HashSet
        boolean addedDuplicate = uniqueColors.add("Red"); 
        
        System.out.println("\nHashSet after additions (Note: No duplicate 'Red'): " + uniqueColors);
        System.out.println("Was duplicate 'Red' added? " + addedDuplicate); // Output: false

        // --- 3. Checking Presence and Size ---
        
        boolean hasGreen = uniqueColors.contains("Green");
        System.out.println("Does the set contain 'Green'? " + hasGreen);
        System.out.println("Current size of the set: " + uniqueColors.size());
        
        // --- 4. Removing Elements ---
        
        boolean removed = uniqueColors.remove("Yellow");
        System.out.println("\nWas 'Yellow' removed? " + removed); 
        System.out.println("HashSet after removal: " + uniqueColors);

        // --- 5. Iterating through the HashSet ---
        
        System.out.println("\n--- Iterating through the unique colors ---");
        // Note: The order is NOT guaranteed to be the insertion order!
        for (String color : uniqueColors) {
            System.out.println("Color: " + color);
        }

        // --- 6. Clearing the Set ---
        uniqueColors.clear();
        System.out.println("\nHashSet after clearing: " + uniqueColors);
        System.out.println("Is the set empty? " + uniqueColors.isEmpty());
    }
}