import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Create {
    public static void main(String[] args) {

        // Create: Problem 1
        // Write code to create a List of Maps. The variable name
        // should be world. Each Map should use Strings for the
        // keys and Integers for the values.
        ArrayList<LinkedHashMap<String, Integer>> world = new ArrayList<>();

        // Create: Problem 2
        // Create a Map with the variable name usa. In this Map,
        // insert the following set of cities and population numbers:
        // New York City -> 8,600,000
        // Los Angeles -> 4,000,000
        // Chicago -> 2,700,000
        // Houston -> 2,400,000
        // Then, add this Map to the List of Maps (world).
        world.add(new LinkedHashMap<String, Integer>());
        world.get(0).put("New York City", 8_600_000);
        world.get(0).put("Los Angeles", 4_000_000);
        world.get(0).put("Chicago", 2_700_000);
        world.get(0).put("Houston", 2_400_000);

        // Create: Problem 3
        // Create another Map with the variable name canada. In
        // this Map, insert the following set of cities and
        // population numbers:
        // Toronto -> 5,400,000
        // Montreal -> 3,500,000
        // Vancouver -> 2,300,000
        // Calgary -> 1,200,000
        // Add this Map to the List of Maps (world).
        LinkedHashMap <String, Integer> canada = new LinkedHashMap<>();
        canada.put("Toronto", 5_400_000);
        canada.put("Montreal", 3_500_000);
        canada.put("Vancouver", 2_300_000);
        canada.put("Calgary", 1_200_000);
        world.add(canada);


        // Create: Problem 4
        // Write code to retrieve the second key-value pair
        // from the first list. Print out the key and the
        // value.

        int counter = 0;
        for (Map.Entry<String, Integer> entry : world.get(0).entrySet()){
            if(counter == 1) {
                System.out.println(entry);
                break;
            }
            counter++;
        }

        // Create: Problem 5
        // Write code to retrieve the first key-value pair
        // from the second list. Print out the key and the
        // value.

         counter = 0;
        for (Map.Entry<String, Integer> entry : world.get(1).entrySet()){
            if(counter == 0) {
                System.out.println(entry);
                break;
            }
            counter++;
        }

    }
}
