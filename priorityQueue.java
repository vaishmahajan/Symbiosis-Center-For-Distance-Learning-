import java.util.PriorityQueue;

public class PriorityQueueExample {

    public static void main(String[] args) {
        
        // Default PriorityQueue is a Min-Heap (smallest element is highest priority)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        // --- Adding Elements ---
        minHeap.offer(30);
        minHeap.offer(10);
        minHeap.offer(50);
        minHeap.offer(20);
        
        System.out.println("Initial Min-Heap: " + minHeap); 
        // Note: The internal array representation (output) is NOT strictly sorted, 
        // but the root (peek) is guaranteed to be the smallest.

        // --- Retrieving and Removing Elements (Priority Order) ---
        
        System.out.println("\nRetrieving elements in priority order (lowest first):");
        
        // The peek() method retrieves the highest-priority element without removing it.
        System.out.println("Peek (Highest Priority/Smallest): " + minHeap.peek()); // Output: 10
        
        // The poll() method retrieves and removes the highest-priority element.
        while (!minHeap.isEmpty()) {
            System.out.println("Polled element: " + minHeap.poll()); 
        }
        // Output will be: 10, 20, 30, 50
    }
}