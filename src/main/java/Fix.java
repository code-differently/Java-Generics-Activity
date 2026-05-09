import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        //Fix: Problem 1
        // BUG 1: ArrayList is missing the diamond operator
        // BUG 2: v is List<String> but the cast is to Integer, wrong type
        // FIX: Added diamond operator and changed cast to String
        List<String> v = new ArrayList<>();
        v.add("test");
        String i = (String) v.get(0);

        //Fix: Problem 2
        // BUG: List<Integer> cannot store a double value like 3.14
        // FIX: Changed the List type to Double to match the value being added
        List<Double> myNumbers = new ArrayList<>();
        myNumbers.add(3.14);

        //Fix: Problem 3
        // BUG: Holder<Integer> but passing a String, type mismatch
        // BUG: Casting a String to Integer will throw a ClassCastException
        // FIX: Changed type parameter to String and removed the bad cast
        Holder<String> holder1 = new Holder<>("Indianapolis");
        System.out.println(holder1);
        System.out.println(holder1.getValue());

        //Fix: Problem 4
        // BUG: int is a primitive and cannot be used as a generic type parameter
        // FIX: Changed int to Integer since generics require wrapper classes
        Holder<Integer> holder2 = new Holder<>(35);

        //Fix: Problem 5
        // BUG: myTemps is List<Double> but assigning the result to int
        // You cannot unbox a Double directly into an int
        // FIX: Changed int to double so unboxing works correctly
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
    }
}

/*
SUMMARY:
This file had five bugs related to generics, type parameters, and boxing.
Problem 1 had two bugs. The ArrayList was missing the diamond operator
and the cast was pulling a String out of the list but treating it as an
Integer which would have crashed at runtime. Problem 2 tried to add a
double value into a List<Integer> which Java will not allow because the
types do not match. Problem 3 created a Holder<Integer> but passed in
a String, then tried to cast that String to an Integer which would throw
a ClassCastException. The fix was to change the type parameter to String.
Problem 4 tried to use a primitive int as a generic type parameter which
is not allowed in Java. Generics only work with wrapper classes so it had
to be Integer. Problem 5 tried to unbox a Double directly into a
primitive int which does not work. It had to be a double, not int, for
the unboxing to succeed. All five bugs came back to the same core idea
which is that generics are strict about types and primitives cannot be
used as type parameters.
*/