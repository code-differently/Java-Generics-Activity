import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Write {

    public static void main(String[] args) {

        // Write: Problem 1

        // Declare a List of Integers
        List<Integer> squares = new ArrayList<>();

        // Add the first five square numbers
        squares.add(1);
        squares.add(4);
        squares.add(9);
        squares.add(16);
        squares.add(25);

        // Display the List
        System.out.println(squares);



        // Write: Problem 2

        // Create a Holder that stores the Integer 37
        Holder<Integer> numberHolder = new Holder<>(37);

        // Display the Holder
        System.out.println(numberHolder);



        // Write: Problem 3

        // Create a Holder that stores the String "Paris"
        Holder<String> cityHolder = new Holder<>("Paris");

        // Display the Holder
        System.out.println(cityHolder);



        // Write: Problem 4

        // Create a Map that stores cities and zip codes
        // String = city name
        // Integer = zip code
        Map<String, Integer> zipCodes = new HashMap<>();



        // Write: Problem 5

        // Add cities and zip codes into the Map
        zipCodes.put("Colorado Springs, Colorado", 80911);
        zipCodes.put("Reynoldsburg, Ohio", 43068);
        zipCodes.put("Rochester, New York", 14617);

        // Display the Map
        System.out.println(zipCodes);

    }

}