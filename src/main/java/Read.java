import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        // Creates an ArrayList named myAges that can hold Integer objects.
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        // Creates an Integer object and stores the value 22 in it. Then prints it out.
        Integer x = 22;
        System.out.println(x);

        //Read: Problem 3
        // Adds x (22) to the myAges list, then adds the Integer value 25 and the int value 27 to the list.
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //Read: Problem 4
        // Gets the value from myAges that is stored at index 2 (27) and stores it in a. Then prints out a to the console.
        int a = myAges.get(2);
        System.out.println(a);

        //Read: Problem 5
        // Creates an instance of the Holder class and stores "Portland" in it. Then prints out myHolder to the console.
        Holder<String> myHolder = new Holder("Portland");
        System.out.println(myHolder);


    }
}
