import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample {

    public static void main(String[] args) {
        
        // 1. Creation: Create an ArrayList to hold String objects
        ArrayList<String> fruits = new ArrayList<String>();
        System.out.println("Initial size of ArrayList: " + fruits.size());

        // --- 2. Adding Elements (Insertion) ---
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        
        // Adding an element at a specific index (index 1)
        fruits.add(1, "Orange"); 

        System.out.println("\nArrayList after adding elements: " + fruits);
        System.out.println("Current size: " + fruits.size());

        // --- 3. Accessing Elements ---
        String firstFruit = fruits.get(0);
        System.out.println("\nFirst element (index 0): " + firstFruit);

        // --- 4. Modifying Elements ---
        fruits.set(3, "Grapes"); // Replace "Cherry" (at index 3) with "Grapes"
        System.out.println("ArrayList after modification: " + fruits);

        // --- 5. Removing Elements ---
        
        // Remove by index
        fruits.remove(0); // Removes "Apple"
        
        // Remove by value (object)
        fruits.remove("Grapes"); 

        System.out.println("ArrayList after removal: " + fruits);
        
        // Check if an element exists
        boolean hasBanana = fruits.contains("Banana");
        System.out.println("Does it contain Banana? " + hasBanana);


        // --- 6. Iterating through the ArrayList ---
        
        System.out.println("\n--- Iterating with Enhanced For Loop ---");
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
        
        System.out.println("\n--- Iterating with Iterator ---");
        Iterator<String> it = fruits.iterator();
        while(it.hasNext()){
            System.out.println("Next fruit: " + it.next());
        }
        
        // --- 7. Clear the ArrayList ---
        fruits.clear();
        System.out.println("\nArrayList after clearing: " + fruits);
    }
}
