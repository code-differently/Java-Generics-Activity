import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        //Fix: Problem 1
        // Bug: The original code stored String values but cast one to Integer, causing
        // ClassCastException at runtime. Found by checking element type vs cast type.
        List<Integer> v = new ArrayList<>();
        v.add(100);
        Integer i = v.get(0);
        System.out.println(i);

        //Fix: Problem 2
        // Bug: List<Integer> cannot accept 3.14 because that is a double/Double.
        // IDE error: incompatible types: double cannot be converted to java.lang.Integer
        List<Integer> myNumbers = new ArrayList<>();
        myNumbers.add(3);

        //Fix: Problem 3
        // Bug: Holder<Integer> was created with a String value, violating generic type safety.
        // Found by compile-time type mismatch in constructor argument.
        Holder<Integer> holder1 = new Holder<>(317);
        System.out.println(holder1);
        System.out.println(holder1.getValue());

        //Fix: Problem 4
        // Bug: Primitive types cannot be used as generic type arguments.
        // IDE error: unexpected type; required: reference, found: int
        Holder<Integer> holder2 = new Holder<>(35);
        System.out.println(holder2.getValue());

        //Fix: Problem 5
        // Bug: myTemps.get(0) returns Double, which cannot be assigned to int directly.
        // Found by compile-time type mismatch: Double cannot be converted to int.
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
        System.out.println(g);
    }
}
