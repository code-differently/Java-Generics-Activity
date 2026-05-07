import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        // Creates a List that stores Integer values.
        // ArrayList is used to hold multiple numbers.
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        // Creates an Integer object with the value 22.
        // This is an example of boxing.
        Integer x = 22;
        // Prints the value of x.
        System.out.println(x);

        //Read: Problem 3
        // Adds the Integer value x into the list.
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //Read: Problem 4
        // Retrieves the value at index 2 from the list.
        // Java automatically converts Integer to int (unboxing).
        int a = myAges.get(2);
        // Prints the value stored in a.
        System.out.println(a);

        //Read: Problem 5
        // Creates a Holder object that stores a String value.
        Holder<String> myHolder = new Holder("Portland");
        // Prints the Holder object using the toString() method.
        System.out.println(myHolder);


    }
}
