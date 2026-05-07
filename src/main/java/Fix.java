import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        //Fix: Problem 1
        //Error: Inconvertible types; cannot cast 'java.lang.String' to 'java.lang.Integer'
        //Solution: Changing i to be  a string and fixing the syntax issues as well
        List<String> v = new ArrayList();
        v.add("test");
        String i = v.get(0);

        //Fix: Problem 2
        //Error: Incompatible types. Found: 'java.lang.Double', required: 'int'
        //Solution: Change 3.14 to 3 because an Integer arraylist requires ints and not doubles
        List<Integer> myNumbers = new ArrayList<>();
        myNumbers.add(3);

        //Fix: Problem 3
        //Errors:
        // Holder<Integer> expects an Integer, but "Indianapolis" is a String.
        //(Integer) holder1.getValue() tries to cast a String to Integer.
        //new Holder("Indianapolis") uses a raw type instead of new Holder<>()
        //Solution: Change the type value to integer(37) instead of string and get rid of the type casting
        Holder<Integer> holder1 = new Holder(37);
        System.out.println(holder1);
        System.out.println(holder1.getValue());

        //Fix: Problem 4
        //Error: Type argument cannot be of a primitive type
        //Solution: Used the wrapper class for int instead of the primitive value
        Holder<Integer> holder2 = new Holder(35);

        //Fix: Problem 5
        //Error: java: incompatible types: java.lang.Double cannot be converted to int
        //Solution: Change g from an int to a double
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
    }
}
