import java.util.ArrayList;
import java.util.HashMap;

public class Write {

    public static void main(String[] args) {

        // Write: Problem 1
        // Declare a List of Integers and add the first five squares
        // to it: 1, 4, 9, 16, 25.
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(4);
        list.add(9);
        list.add(16);
        list.add(25);

        // Write: Problem 2
        // Declare a Holder that contains the number 37, and
        // display it.

        Holder<Integer> holder = new Holder<>(37);
        System.out.println(holder);

        // Write: Problem 3
        // Declare a Holder that contains the String "Paris",
        // and display it.

        Holder<String> holder2 = new Holder<>("Paris");
        System.out.println(holder2);

        // Write: Problem 4
        // Declare a Map that maps cities to their zip codes.
        // Each city should be stored as a String and each
        // zip code should be stored as an Integer.
        HashMap<String, Integer> locations = new HashMap<>();

        // Write: Problem 5
        // Add the following values to the Map:
        // * Colorado Springs, Colorado (80911)
        // * Reynoldsburg, Ohio (43068)
        // * Rochester, New York (14617)

        locations.put("Colorado Springs", 80911);
        locations.put("Reynoldsburg", 43068);
        locations.put("Rochester", 14617);


    }

}
