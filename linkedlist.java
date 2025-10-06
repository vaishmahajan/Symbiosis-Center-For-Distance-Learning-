import java.util.LinkedList;

public class LinkedListExample {

    public static void main(String[] args) {
        
        // 1. Creation: Create a LinkedList to hold String objects
        LinkedList<String> groceries = new LinkedList<String>();
        System.out.println("Initial list: " + groceries);

        // --- 2. Adding Elements (Stack/Queue Operations) ---
        
        // Add to the end (standard list operation)
        groceries.add("Milk"); 
        groceries.add("Bread");
        
        // Add to the front (Queue/Deque operation)
        groceries.addFirst("Eggs"); 
        
        // Add to the end (Queue/Deque operation)
        groceries.addLast("Cheese"); 
        
        // Insert at a specific index
        groceries.add(2, "Apples"); 

        System.out.println("\nList after additions: " + groceries);
        System.out.println("Current size: " + groceries.size());

        // --- 3. Accessing Elements (First, Last, and Index) ---
        
        String first = groceries.getFirst();
        String last = groceries.getLast();
        String itemAtIndex = groceries.get(3); // Accessing by index is O(n)
        
        System.out.println("\nFirst item: " + first);
        System.out.println("Last item: " + last);
        System.out.println("Item at index 3: " + itemAtIndex);

        // --- 4. Removing Elements ---
        
        // Remove the first item
        groceries.removeFirst(); // Removes "Eggs"
        
        // Remove the last item
        groceries.removeLast();  // Removes "Cheese"
        
        // Remove by index
        groceries.remove(1);     // Removes "Bread" (new index 1)
        
        System.out.println("\nList after removals: " + groceries);
        
        // --- 5. Iterating through the LinkedList ---
        
        System.out.println("\n--- Iterating with Enhanced For Loop ---");
        for (String item : groceries) {
            System.out.println("Groceries: " + item);
        }

        // --- 6. Check for emptiness ---
        if (!groceries.isEmpty()) {
            groceries.clear();
        }
        System.out.println("\nList after clearing: " + groceries);
    }
}