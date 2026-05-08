import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        // Fix: Problem 1

        // BUG:
        // The List stores Strings, but the code tries to cast
        // a String into an Integer.
        // This causes a ClassCastException.

        List<String> v = new ArrayList<>();
        v.add("test");

        // Corrected:
        String i = v.get(0);
        System.out.println(i);



        // Fix: Problem 2

        // BUG:
        // List<Integer> can only store Integer values.
        // 3.14 is a double value, not an Integer.
        // IDE Error:
        // incompatible types: double cannot be converted to Integer

        List<Double> myNumbers = new ArrayList<>();
        myNumbers.add(3.14);

        System.out.println(myNumbers);



        // Fix: Problem 3

        // BUG:
        // Holder<Integer> cannot store a String value.
        // "Indianapolis" is a String, not an Integer.

        Holder<String> holder1 = new Holder<>("Indianapolis");

        System.out.println(holder1);

        // BUG:
        // Cannot cast a String to Integer.
        // Corrected by retrieving it as a String.

        System.out.println(holder1.getValue());



        // Fix: Problem 4

        // BUG:
        // Generics cannot use primitive types like int.
        // Must use wrapper classes such as Integer.

        Holder<Integer> holder2 = new Holder<>(35);

        System.out.println(holder2.getValue());



        // Fix: Problem 5

        // BUG:
        // myTemps stores Double values.
        // Cannot store a Double directly into an int variable
        // without conversion.

        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);

        // Corrected:
        double g = myTemps.get(0);

        System.out.println(g);
    }
}