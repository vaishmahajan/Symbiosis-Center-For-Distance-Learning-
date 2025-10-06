import java.util.ArrayList;
import java.util.List; // Import the List interface

public class ArrayListWithListInterface {

    public static void main(String[] args) {
        
        // 1. Declaration: Use the List interface type
        // 2. Instantiation: Use the concrete ArrayList class
        List<String> planets = new ArrayList<>();
        
        System.out.println("List created using the List interface.");

        // --- Standard List Operations ---

        // Adding elements
        planets.add("Mercury");
        planets.add("Venus");
        planets.add("Earth");
        planets.add(3, "Mars"); // Insert at index 3

        System.out.println("\nPlanets in the list: " + planets);

        // Accessing elements
        String thirdPlanet = planets.get(2);
        System.out.println("Third planet: " + thirdPlanet); // Output: Earth
        
        // Removing an element
        planets.remove("Venus");
        
        // Iterating
        System.out.println("\nPlanets after removing Venus:");
        for (String planet : planets) {
            System.out.println("- " + planet);
        }
        
        System.out.println("\nFinal size: " + planets.size());
    }
}