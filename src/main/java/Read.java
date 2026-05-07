import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        //Creates an empty arraylist of Integers
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        //Prints out the value of x, which is 22
        Integer x = 22;
        System.out.println(x);

        //Read: Problem 3
        //Adds the integer value of x, 25, and 27 to the list of Integers (myAges)
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //Read: Problem 4
        //Gets the value at index 2 of the list of Integers (myAges) and assigns it to a variable a.
        // Then, it prints out the value of a, which is 27
        int a = myAges.get(2);
        System.out.println(a);

        //Read: Problem 5
        // Creates a new Holder object that holds a String value of "Portland".
        // Then, it prints out the value of myHolder, which is "This is a Holder that contains: {Portland}"
        Holder<String> myHolder = new Holder("Portland");
        System.out.println(myHolder);


    }
}
