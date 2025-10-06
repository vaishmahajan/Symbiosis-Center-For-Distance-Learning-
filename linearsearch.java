public class LinearSearchBasic {

    public static void main(String[] args) {
        int[] data = {15, 20, 8, 45, 12, 7};
        int target = 45; // The value we are searching for
        int index = -1;  // Variable to store the index of the target

        // Iterate through the array elements
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                index = i; // Target found, store the index
                break;     // Exit the loop immediately
            }
        }

        // Check the result and print the output
        if (index != -1) {
            System.out.println("Element " + target + " found at index: " + index);
        } else {
            System.out.println("Element " + target + " not found in the array.");
        }
    }
}
