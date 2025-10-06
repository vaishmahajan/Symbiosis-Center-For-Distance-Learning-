import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

    public static void main(String[] args) {
        
        // 1. Creation: Declare using the Map interface and instantiate LinkedHashMap.
        // Keys: String (Product ID), Values: Integer (Quantity)
        Map<String, Integer> inventory = new LinkedHashMap<>();
        
        System.out.println("LinkedHashMap created.");

        // --- 2. Adding Elements (Insertion Order is Recorded) ---
        
        inventory.put("A101", 150); // 1st entry
        inventory.put("B202", 50);  // 2nd entry
        inventory.put("C303", 25);  // 3rd entry
        inventory.put("D404", 300); // 4th entry

        System.out.println("\nMap after initial additions: " + inventory);

        // --- 3. Updating and Checking ---
        
        // Updating an existing key's value does NOT change its position.
        inventory.put("B202", 75); 
        
        // New entry is added to the end.
        inventory.put("E505", 10);
        
        System.out.println("Map after update and new addition: " + inventory);
        System.out.println("Quantity of C303: " + inventory.get("C303"));

        // --- 4. Iterating (Confirming Insertion Order) ---
        
        System.out.println("\n--- Iterating over Inventory (Insertion Order) ---");
        // The iteration order will be: A101, B202, C303, D404, E505
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Qty: " + entry.getValue());
        }
        
        // --- 5. Removal ---
        inventory.remove("D404");
        System.out.println("\nMap after removing D404: " + inventory);
    }
}

