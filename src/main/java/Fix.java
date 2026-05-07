import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        // Fix: Problem 1
        /* java: incompatible types: java.lang.String cannot be converted to java.lang.Integer
         The code is trying to convert a string ton an integer. To fix this, we must make i hold a String instead and remove the cast.
          We also must add <> to ArrayList. */
        List<String> v = new ArrayList<>();
        v.add("test");
        String i = v.get(0);

        //Fix: Problem 2
        /* java: no suitable method found for add(double)
            The code is trying to add a double to the ArrayList. To fix, I changed the type of the List
            to Double.
         */
        List<Double> myNumbers = new ArrayList<>();
        myNumbers.add(3.14);

        //Fix: Problem 3
        Holder<Integer> holder1 = new Holder("Indianapolis");
        System.out.println(holder1);
        System.out.println((Integer)holder1.getValue());

        //Fix: Problem 4
        /* The type of the Holder must be an object. To fix, I changed the type of the Holder to
         Integer */
        Holder<Integer> holder2 = new Holder(35);

        //Fix: Problem 5
        /* java: incompatible types: java.lang.Double cannot be converted to int
            The code is trying to convert a double to an int. To fix this, we must change the type of g to double.
         */
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
    }
}
