import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {


        //Fix: Problem 1
        // bug 1: missing diamond operator on ArrayList - IDE says "ArrayList is a raw type. References to generic type ArrayList<E> should be parameterized"
        // bug 2: v is a List<String> so v.get(0) returns a String, can't cast it to Integer - IDE says "Cannot cast from String to Integer"
        List<String> v = new ArrayList<>();
        v.add("test");
        String i = v.get(0);

        //Fix: Problem 2
        // bug: 3.14 is a double but the list only holds Integers - IDE says "The method add(Integer) in the type List<Integer> is not applicable for the arguments (double)"
        List<Integer> myNumbers = new ArrayList<>();
        myNumbers.add(3);

        
        //Fix: Problem 3
        // bug 1: Holder<Integer> says it holds an Integer but we passed a String, the type parameter needs to match what we're storing
        // bug 2: casting holder1.getValue() to Integer would crash at runtime since the value is actually a String, removed the cast
        Holder<String> holder1 = new Holder<>("Indianapolis");
        System.out.println(holder1);
        System.out.println(holder1.getValue());

        //Fix: Problem 4
        // bug: can't use primitive types in generics - IDE says "Syntax error, insert "Dimensions" to complete ReferenceType"
        // changed int to its wrapper class Integer
        Holder<Integer> holder2 = new Holder<>(35);

        //Fix: Problem 5
        // bug: myTemps is a List<Double> so get(0) returns a Double, you can't store that in an int
        // IDE says "Type mismatch: cannot convert from Double to int"
        // changed int to double so the types match
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
    }
}
