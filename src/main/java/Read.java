import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        // Creates an empty ArrayList that can store Integer values only.
        // The List interface type lets us swap implementations later if needed.
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        // Creates an Integer wrapper object containing 22.
        Integer x = 22;
        // Prints the value of x.
        System.out.println(x);

        //Read: Problem 3
        // Adds x (22) to the list.
        myAges.add(x);
        // Adds 25 using the Integer wrapper factory method.
        myAges.add(Integer.valueOf(25));
        // Adds 27 using autoboxing from int to Integer.
        myAges.add(27);

        //Read: Problem 4
        // Retrieves the value at index 2 (the third value, 27).
        // Integer is automatically unboxed into primitive int.
        int a = myAges.get(2);
        // Prints 27.
        System.out.println(a);

        //Read: Problem 5
        // Creates a Holder that stores a String value.
        Holder<String> myHolder = new Holder<>("Portland");
        // Prints the Holder object, which calls Holder.toString().
        System.out.println(myHolder);

        // Expected output:
        // 22
        // 27
        // This is a Holder that contains: {Portland}

        // Summary:
        // This program demonstrates Java generics with List<Integer> and Holder<String>,
        // and it shows boxing/autoboxing and unboxing in common collection operations.

    }
}
