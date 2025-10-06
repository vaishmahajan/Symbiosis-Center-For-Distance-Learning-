import java.util.HashMap;
import java.util.Map; // Import the Map interface

public class HashMapWithMapInterface {

    public static void main(String[] args) {
        
        // 1. Declaration: Use the Map interface type
        // 2. Instantiation: Use the concrete HashMap class
        // Keys are String (country names), Values are Integer (population in millions)
        Map<String, Integer> countryPopulations = new HashMap<>();
        
        System.out.println("Map created using the Map interface.");

        // --- Standard Map Operations ---

        // Adding key-value pairs using put()
        countryPopulations.put("India", 1400);
        countryPopulations.put("China", 1412);
        countryPopulations.put("USA", 330);
        countryPopulations.put("Indonesia", 270);

        System.out.println("\nMap after adding elements: " + countryPopulations);

        // Accessing a value using get()
        int usPop = countryPopulations.get("USA");
        System.out.println("Population of USA: " + usPop + " million");

        // Checking if a key exists
        boolean hasIndia = countryPopulations.containsKey("India");
        System.out.println("Does the map contain 'India'? " + hasIndia);
        
        // Replacing a value
        countryPopulations.put("China", 1410); // Overwrites the old value for "China"
        System.out.println("Map after updating China's population: " + countryPopulations);

        // Removing a key-value pair
        countryPopulations.remove("Indonesia");
        
        // --- Iterating over Keys and Values ---
        
        System.out.println("\n--- Iterating over Key-Value Pairs ---");
        // Using entrySet() to get both key and value
        for (Map.Entry<String, Integer> entry : countryPopulations.entrySet()) {
            System.out.println("Country: " + entry.getKey() + ", Pop: " + entry.getValue());
        }
        
        System.out.println("\nFinal size: " + countryPopulations.size());
    }
}