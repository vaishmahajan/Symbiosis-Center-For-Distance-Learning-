public class BubbleSort {

    /**
     * Sorts an array of integers using the Bubble Sort algorithm.
     * * @param arr The array to be sorted.
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        int temp; // Temporary variable for swapping

        // Outer loop: controls the number of passes
        // A maximum of n-1 passes are needed
        for (int i = 0; i < n - 1; i++) {
            // Inner loop: compares adjacent elements and performs the swap
            // In each pass, the largest unsorted element "bubbles up" to its correct position.
            // We can stop the inner loop earlier (j < n - 1 - i) because the last 'i' elements are already sorted.
            for (int j = 0; j < n - 1 - i; j++) {
                
                // Compare two adjacent elements
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Helper method to print the array
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        System.out.print("Original array: ");
        printArray(numbers);

        // Call the bubble sort method
        bubbleSort(numbers);

        System.out.print("Sorted array: ");
        printArray(numbers);
    }
}