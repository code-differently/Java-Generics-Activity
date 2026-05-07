import java.util.*;

public class Create {
    public static void main(String[] args) {

        // Create: Problem 1
        // Create a List of Maps.
        // Each Map uses String keys and Integer values.
        List<Map<String, Integer>> world = new ArrayList<>();


        // Create: Problem 2
        // Create a USA map with city populations.
        Map<String, Integer> usa = new HashMap<>();

        usa.put("New York City", 8600000);
        usa.put("Los Angeles", 4000000);
        usa.put("Chicago", 2700000);
        usa.put("Houston", 2400000);
        usa.put("Washington, D.C.", 700000);

        // Add usa map to world list
        world.add(usa);


        // Create: Problem 3
        // Create a Canada map with city populations.
        Map<String, Integer> canada = new HashMap<>();

        canada.put("Toronto", 5400000);
        canada.put("Montreal", 3500000);
        canada.put("Vancouver", 2300000);
        canada.put("Calgary", 1200000);
        canada.put("Ottawa", 900000);

        // Add canada map to world list
        world.add(canada);


        // Create: Problem 4
        // Retrieve the second key-value pair
        // from the first map (usa).

        Map<String, Integer> firstMap = world.get(0);

        // Convert map entries into a list
        List<Map.Entry<String, Integer>> usaEntries =
                new ArrayList<>(firstMap.entrySet());

        // Get second key-value pair
        Map.Entry<String, Integer> pair1 = usaEntries.get(1);

        System.out.println("Key: " + pair1.getKey());
        System.out.println("Value: " + pair1.getValue());


        // Create: Problem 5
        // Retrieve the first key-value pair
        // from the second map (canada).

        Map<String, Integer> secondMap = world.get(1);

        // Convert map entries into a list
        List<Map.Entry<String, Integer>> canadaEntries =
                new ArrayList<>(secondMap.entrySet());

        // Get first key-value pair
        Map.Entry<String, Integer> pair2 = canadaEntries.get(0);

        System.out.println("Key: " + pair2.getKey());
        System.out.println("Value: " + pair2.getValue());
    }
}