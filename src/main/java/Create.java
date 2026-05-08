import java.util.*;

public class Create {
    public static void main(String[] args) {

        // Create: Problem 1
        // Create a List that stores Maps.
        // Each Map uses String keys and Integer values.
        List<Map<String, Integer>> world = new ArrayList<>();


        // Create: Problem 2
        // Create a Map named usa and add city populations.
        Map<String, Integer> usa = new LinkedHashMap<>();

        usa.put("New York City", 8600000);
        usa.put("Los Angeles", 4000000);
        usa.put("Chicago", 2700000);
        usa.put("Houston", 2400000);

        // Add usa map into world list
        world.add(usa);


        // Create: Problem 3
        // Create a Map named canada and add city populations.
        Map<String, Integer> canada = new LinkedHashMap<>();

        canada.put("Toronto", 5400000);
        canada.put("Montreal", 3500000);
        canada.put("Vancouver", 2300000);
        canada.put("Calgary", 1200000);

        // Add canada map into world list
        world.add(canada);


        // Create: Problem 4
        // Retrieve the second key-value pair from the first map (usa)
        List<Map.Entry<String, Integer>> usaEntries =
                new ArrayList<>(world.get(0).entrySet());

        System.out.println(
                usaEntries.get(1).getKey() + " -> " +
                        usaEntries.get(1).getValue()
        );


        // Create: Problem 5
        // Retrieve the first key-value pair from the second map (canada)
        List<Map.Entry<String, Integer>> canadaEntries =
                new ArrayList<>(world.get(1).entrySet());

        System.out.println(
                canadaEntries.get(0).getKey() + " -> " +
                        canadaEntries.get(0).getValue()
        );

    }
}