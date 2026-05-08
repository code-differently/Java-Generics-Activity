import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        // Read: Problem 1

        // Creates a List that stores Integer objects.
        // ArrayList is being used as the implementation.
        List<Integer> myAges = new ArrayList<>();



        // Read: Problem 2

        // Creates an Integer object with the value 22.
        // This is an example of autoboxing because Java
        // automatically converts the int into an Integer object.
        Integer x = 22;

        // Prints the value stored in x.
        System.out.println(x);



        // Read: Problem 3

        // Adds the Integer value stored in x into the List.
        myAges.add(x);

        // Adds an Integer object with the value 25 into the List.
        // Integer.valueOf() manually creates an Integer object.
        myAges.add(Integer.valueOf(25));

        // Adds 27 into the List.
        // Java automatically converts the int into an Integer object.
        // This is another example of autoboxing.
        myAges.add(27);



        // Read: Problem 4

        // Retrieves the value at index 2 from the List.
        // Index 2 contains the value 27.
        // Java automatically converts the Integer object
        // into a primitive int. This is called unboxing.
        int a = myAges.get(2);

        // Prints the value of a.
        System.out.println(a);



        // Read: Problem 5

        // Creates a Holder object that stores a String value.
        // The String stored is "Portland".
        Holder<String> myHolder = new Holder("Portland");

        // Prints the Holder object.
        // This automatically calls the toString() method
        // from the Holder class.
        System.out.println(myHolder);


    }
}