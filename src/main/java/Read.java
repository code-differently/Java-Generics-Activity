import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        //Declare a list for MyAges, ArrayList for Integer Wrapper
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        //Declare a variable for the Integer wrapper for x.
        Integer x = 22;
        System.out.println(x);

        //Read: Problem 3
        //Add x to the list of myAges, then add the value of the Integer
        // wrapper class 25, then finally
        // the hardcoded 27 intger
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //Read: Problem 4
        // Get the value at index 2, then store it in an integer primitive variable.
        int a = myAges.get(2);
        System.out.println(a);

        //Read: Problem 5
        // Assign Holder Data Structure, set it to specified String type via Generics.
        Holder<String> myHolder = new Holder("Portland");
        System.out.println(myHolder);


    }
}
