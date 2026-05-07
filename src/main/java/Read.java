import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        List<Integer> myAges = new ArrayList<>(); // makes an arraylist that can only hold Integers

        //Read: Problem 2
        Integer x = 22; // assigns int 22 value to Int variable x
        System.out.println(x); // prints x which is 22

        //Read: Problem 3
        myAges.add(x); // adds x aka 22 to the list
        myAges.add(Integer.valueOf(25)); // boxing manually wraps 25 into an Integer then adds it
        myAges.add(27); // autoboxing automatically wraps 27 into an Integer before it starts adding it to the list

        //Read: Problem 4
        int a = myAges.get(2); // gets the item at index 2 (27) and unboxes it from Integer back to int
        System.out.println(a); // prints a, output: 27

        //Read: Problem 5
        Holder<String> myHolder = new Holder("Portland"); // creates a Holder typed for String with the value "Portland"
        System.out.println(myHolder); // calls toString on myHolder, output: This is a Holder that contains: {Portland}

        // Summary: this code shows how boxing, unboxing, and autoboxing work with a generic list.
        // It also uses the Holder class with a String type parameter and prints it.
        // Full output:
        // 22
        // 27
        // This is a Holder that contains: {Portland}
    }
}
