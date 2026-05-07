import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Create {
    public static void main(String[] args) {

        // Create: Problem 1
        // Write code to create a List of Maps. The variable name
        // should be world. Each Map should use Strings for the
        // keys and Integers for the values.
        List<Map<String, Integer>> world = new ArrayList<>();


        // Create: Problem 2
        // Create a Map with the variable name usa. In this Map,
        // insert the following set of cities and population numbers:
        // New York City -> 8,600,000
        // Los Angeles -> 4,000,000
        // Chicago -> 2,700,000
        // Houston -> 2,400,000
        // Then, add this Map to the List of Maps (world).
        Map<String, Integer> usa = Map.of(
                "New York City", 8600000,
                "Los Angeles", 4000000,
                "Chicago", 2700000,
                "Houston", 2400000
        );
        world.add(usa);


        // Create: Problem 3
        // Create another Map with the variable name canada. In
        // this Map, insert the following set of cities and
        // population numbers:
        // Toronto -> 5,400,000
        // Montreal -> 3,500,000
        // Vancouver -> 2,300,000
        // Calgary -> 1,200,000
        // Add this Map to the List of Maps (world).
        Map<String, Integer> canada = Map.of(
                "Toronto", 5400000,
                "Montreal", 3500000,
                "Vancouver", 2300000,
                "Calgary", 1200000
        );
        world.add(canada);


        // Create: Problem 4
        // Write code to retrieve the second key-value pair
        // from the first list. Print out the key and the
        // value.
        
         Map<String, Integer> firstMap = world.get(0);
         String secondKey = (String) firstMap.keySet().toArray()[1];
         Integer secondValue = firstMap.get(secondKey);
         System.out.println("Key: " + secondKey + ", Value: " + secondValue);


        // Create: Problem 5
        // Write code to retrieve the first key-value pair
        // from the second list. Print out the key and the
        // value.
        Map<String, Integer> secondMap = world.get(1);
        String firstKey = (String) secondMap.keySet().toArray()[0];
        Integer firstValue = secondMap.get(firstKey);
        System.out.println("Key: " + firstKey + ", Value: " + firstValue);

    }
}
