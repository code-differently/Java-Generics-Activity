import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        //Fix: Problem 1
        //Cannot cast a String to an Integer error. To fix this, we should either change the type of the list to List<String> or ensure that we are adding Integer values to the list and retrieving them as Integers.
        List<Integer> v = new ArrayList();
        v.add(37);
        Integer i = (Integer)v.get(0);

        //Fix: Problem 2
        //Cannot add a double value to a List of Integers. To fix this, we should either change the type of the list to List<Double> or ensure that we are adding Integer values to the list.
        //Changed to whole number to resolve.
        List<Integer> myNumbers = new ArrayList<>();
        myNumbers.add(3);

        //Fix: Problem 3
        //Cannot cast a String to an Integer error. To fix this, we should either change the type of the Holder to Holder<String> or ensure that we are storing Integer values in the Holder and retrieving them as Integers.
        //Changed string to integer to resolve.
        Holder<Integer> holder1 = new Holder(100);
        System.out.println(holder1);
        System.out.println((Integer)holder1.getValue());

        //Fix: Problem 4
        //Cannot use a primitive type as a generic type parameter. To fix this, we should use the wrapper class Integer instead of the primitive type int when declaring the Holder.
        //Changed to Integer to resolve.
        Holder<Integer> holder2 = new Holder(35);

        //Fix: Problem 5
        //Cannot cast a Double to an Integer error. To fix this, we should either change the type of the list to List<Double> or ensure that we are adding Integer values to the list and retrieving them as Integers.
        //Changed to Double to resolve.
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
    }
}
