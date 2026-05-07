import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

       // BUG:
        // The list stores String objects, but the code tries to cast
        // the retrieved value to Integer.
        //
        // How found:
        // v.get(0) returns "test", which is a String.
        // Casting String to Integer causes:
        // java.lang.ClassCastException at runtime.
        //fix: change the list to store Integer objects instead of String objects.
         List<String> v = new ArrayList<>();
        v.add("test");

        // Corrected type
        String i = v.get(0);

        System.out.println(i);

       
         // BUG:
        // List<Integer> can only store Integer values,
        // but 3.14 is a double.
        //
        // IDE Error:
        // incompatible types: double cannot be converted to Integer
         //Fix: Problem 2
        List<Double> myNumbers = new ArrayList<>();
        myNumbers.add(3.14);

        System.out.println(myNumbers);

      
// Fix: Problem 3

        // BUG:
        // Holder<Integer> expects Integer data,
        // but "Indianapolis" is a String.
        //
        // IDE Error:
        // incompatible types: String cannot be converted to Integer

        Holder<String> holder1 = new Holder<>("Indianapolis");

        System.out.println(holder1);

        // Corrected retrieval type
        System.out.println(holder1.getValue());


        // Fix: Problem 4

        // BUG:
        // Generics cannot use primitive types like int.
        // They must use wrapper classes.
        //
        // IDE Error:
        // unexpected type
        // required: reference
        // found: int

        Holder<Integer> holder2 = new Holder<>(35);

        System.out.println(holder2);

      // Fix: Problem 5

        // BUG:
        // myTemps.get(0) returns a Double,
        // but the code tries to store it in an int.
        //
        // IDE Error:
        // incompatible types: Double cannot be converted to int

        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);

        // Corrected variable type
        double g = myTemps.get(0);

        System.out.println(g);

       
    }
}
