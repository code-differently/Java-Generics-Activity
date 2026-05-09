import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Write {

    public static void main(String[] args) {

        // Write: Problem 1
        // Declare a List of Integers and add the first five squares
        // to it: 1, 4, 9, 16, 25.
        List<Integer> squares = new ArrayList<>();
        squares.add(1);
        squares.add(4);
        squares.add(9);
        squares.add(16);
        squares.add(25);

        // Write: Problem 2
        // Declare a Holder that contains the number 37, and
        // display it.
        Holder<Integer> numberHolder = new Holder<>(37);
        System.out.println(numberHolder);

        // Write: Problem 3
        // Declare a Holder that contains the String "Paris",
        // and display it.
        Holder<String> cityHolder = new Holder<>("Paris");
        System.out.println(cityHolder);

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

        System.out.println(zipCodes);
    }
}

/*
SUMMARY:
This file had me apply what I learned from Read and Holder by writing
my own implementations. Problem 1 had me create a List of Integers using
generics and add the first five perfect squares using autoboxing since
I was passing raw int values into a List<Integer>. Problem 2 had me
create a Holder that stores an Integer and print it using the toString
method we saw in Holder.java. Problem 3 did the same thing but with a
String, which showed me how flexible generic classes are since I did not
have to change anything about Holder to make it work with a completely
different type. Problem 4 introduced Maps and had me declare one using
two type parameters, String for keys and Integer for values. Problem 5
had me populate that Map with real city and zip code data using put().
*/