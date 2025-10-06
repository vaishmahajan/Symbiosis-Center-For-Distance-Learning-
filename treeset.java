import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {

    public static void main(String[] args) {
        
        // 1. Creation: Create a TreeSet to hold String objects.
        // Elements will be automatically sorted alphabetically (natural order).
        Set<String> sortedNames = new TreeSet<>();
        
        System.out.println("Initial TreeSet created.");

        // --- 2. Adding Elements ---
        
        // Note the unsorted insertion order
        sortedNames.add("Charlie");
        sortedNames.add("Alice");
        sortedNames.add("Bob");
        sortedNames.add("Edward");
        
        // Adding a duplicate element (it will be ignored)
        boolean addedDuplicate = sortedNames.add("Alice"); 
        
        System.out.println("\nSet after additions (Automatically Sorted): " + sortedNames);
        System.out.println("Was duplicate 'Alice' added? " + addedDuplicate); // Output: false

        // --- 3. Removing Elements and Checking Size ---
        
        sortedNames.remove("Edward");
        System.out.println("Set after removing 'Edward': " + sortedNames);
        System.out.println("Current size: " + sortedNames.size());

        // --- 4. Navigating the Sorted Set (Unique TreeSet Methods) ---
        
        // TreeSet provides methods to find specific elements based on order
        System.out.println("\n--- Navigating the Set ---");
        System.out.println("First element (lowest): " + ((TreeSet<String>) sortedNames).first());
        System.out.println("Last element (highest): " + ((TreeSet<String>) sortedNames).last());
        // floor() returns the greatest element less than or equal to the given element
        System.out.println("Floor of 'C': " + ((TreeSet<String>) sortedNames).floor("C"));

        // --- 5. Iterating (Confirming Sorted Order) ---
        
        System.out.println("\n--- Iterating in Natural Sorted Order ---");
        for (String name : sortedNames) {
            System.out.println("Name: " + name);
        }

        // --- 6. Clearing ---
        sortedNames.clear();
        System.out.println("\nSet after clearing: " + sortedNames);
    }
}
