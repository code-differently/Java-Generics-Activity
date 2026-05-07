import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        //This code is declaring a List of generic integer types and initializing it as an ArrayList of integer named ages.
        //No output is produced by this code, but it creates an empty list that can hold Integer values.
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        //This code is declaring an Integer variable named x and initializing it with the value 22.
        //It then prints the value of x, which is 22.
        Integer x = 22;
        System.out.println(x);

        //Read: Problem 3
        //This code is adding three Integer values to the myAges list: the value of x (which is 22), the Integer value 27, and the int value 25 (which is autoboxed to an Integer).
        // After this code executes, the myAges list will contain the values [22, 25, 27].
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //Read: Problem 4
        // This code is retrieving the Integer value at index 2 from the myAges list and storing it in an int variable named a. 
        // Since the myAges list contains the values [22, 25, 27], the value at index 2 is 27. The code then prints the value of a, which is 27.
        int a = myAges.get(2);
        System.out.println(a);

        //Read: Problem 5
        //This code is declaring a Holder that can hold a String value and initializing it with the String "Portland".
        //It then prints the contents of the Holder using its toString() method, which will output: "This is a Holder that contains: {Portland}".
        Holder<String> myHolder = new Holder("Portland");
        System.out.println(myHolder);


    }
    
}
