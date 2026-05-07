import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Write {

    public static void main(String[] args) {

        // Write: Problem 1
        // Declare a List of Integers and add the first five squares
        // to it: 1, 4, 9, 16, 25.


        //Make list and add all of the individual values to the Integer wrapped ArrayList!

        List<Integer> squares = new ArrayList<>();

        squares.add(1);
        squares.add(4);
        squares.add(9);
        squares.add(16);
        squares.add(25);

        System.out.println(squares);

        // Write: Problem 2
        // Declare a Holder that contains the number 37, and
        // display it.

        //Use Holder to store Integer Wrapper
        Holder<Integer> hold37 = new Holder<>(37);
        System.out.println(hold37);


        // Write: Problem 3
        // Declare a Holder that contains the String "Paris",
        // and display it.

        //Use Holder to store String Wrapper
        Holder<String> parisHolder = new Holder<>("Paris");
        System.out.println(parisHolder);

        // Write: Problem 4
        // Declare a Map that maps cities to their zip codes.
        // Each city should be stored as a String and each
        // zip code should be stored as an Integer.

        Map<String, Integer> zipCodes = new HashMap<>();

        // Write: Problem 5
        // Add the following values to the Map:
        // * Colorado Springs, Colorado (80911)
        // * Reynoldsburg, Ohio (43068)
        // * Rochester, New York (14617)

        zipCodes.put("Colorado Springs, Colorado", 80911);
        zipCodes.put("Reynoldsburg, Ohio", 43068);
        zipCodes.put("Rochester, New York", 14617);

    }

}
