import java.util.ArrayList;
import java.util.HashMap;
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
        Map<String, Integer> usa = new HashMap<>();
        usa.put("New York City", 8600000);
        usa.put("Los Angeles", 4000000);
        usa.put("Chicago", 2700000);
        usa.put("Houston", 2400000);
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
        Map<String, Integer> canada = new HashMap<>();
        canada.put("Toronto", 5400000);
        canada.put("Montreal", 3500000);
        canada.put("Vancouver", 2300000);
        canada.put("Calgary", 1200000);
        world.add(canada);

        // Create: Problem 4
        // Write code to retrieve the second key-value pair
        // from the first list. Print out the key and the
        // value.
        Map.Entry<String, Integer> secondUSAEntry =
                new ArrayList<>(world.get(0).entrySet()).get(1);
        System.out.println("Key: " + secondUSAEntry.getKey());
        System.out.println("Value: " + secondUSAEntry.getValue());

        // Create: Problem 5
        // Write code to retrieve the first key-value pair
        // from the second list. Print out the key and the
        // value.
        Map.Entry<String, Integer> firstCanadaEntry =
                new ArrayList<>(world.get(1).entrySet()).get(0);
        System.out.println("Key: " + firstCanadaEntry.getKey());
        System.out.println("Value: " + firstCanadaEntry.getValue());

    }
}

/*
SUMMARY:
This file had me design my own solution using everything from the previous
steps. Problem 1 had me create a List of Maps which means combining two
generic types together. The full type signature is
List<Map<String, Integer>> which tells Java this List holds Maps where
every key is a String and every value is an Integer. Problems 2 and 3
had me build out two separate Maps for USA and Canada with city names
as keys and population numbers as values, then add each one to the world
List. Problems 4 and 5 had me retrieve specific entries from those Maps.
Since Maps are unordered I had to convert the entrySet to an ArrayList
first so I could use index-based access with get(). The key thing I took
away from this is that generics can be nested inside each other which
lets you build complex data structures while still keeping full type
safety throughout.
*/