import java.util.ArrayList;
import java.util.List;

public class Read {
    // main method
        public static void main(String[] args) {

        //declare a List of Integers of myAges.
        //Integer is the type parameter
        //List<Integer> means the list can only store Integer objects
        //<> is the diamond operator, so Java infers the type automatically
        List<Integer> myAges = new ArrayList<>();

        //declare an Integer variable x and assign it the value 22, then display it.
        //Integer is a wrapper class
        //Java automatically converts 22 into an Integer object
        Integer x = 22;
        System.out.println(x);

        //Add the following values to myAges: x, 25, and 27.
        //Manual boxing
        //Primitive 25 → Integer object
        //Autoboxing
        //Java converts 27 to Integer.valueOf(27)
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //declare an Integer variable a and assign it the value of the third element in myAges, then display it.
        //Unboxing
        //myAges.get(2) returns an Integer
        //Java automatically converts it to primitive int
        int a = myAges.get(2);
        System.out.println(a);

        //declare a Holder that contains the String "Portland", and display it.
        // Generics
        //Type Parameter
        //Missing Diamond Operator

        //Holder<String> uses generic type String
        //"Portland" is stored as a String

        // syntax should be:

        Holder<String> myHolder = new Holder<>("Portland");
        System.out.println(myHolder);


    }
}
/*The code stores ages in a generic list, demonstrates boxing/unboxing behavior, and uses a generic Holder object to store a string value.

Assuming the Holder class has a normal toString() method that returns its stored value, the output would be:

22
27
Portland*/