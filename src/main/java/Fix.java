import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        //Fix: Problem 1

        // First fix, converted the Integer to String utilizing the
        // Integer.parseInt() method.
        List<String> v = new ArrayList();
        v.add("test");
        Integer i = Integer.parseInt(v.get(0));

        //Fix: Problem 2
        //If you want to store a decimal number, please have your arrayList accept the type double
        List<Double> myNumbers = new ArrayList<>();
        myNumbers.add(3.14);

        //Fix: Problem 3
        Holder<Integer> holder1 = new Holder("Indianapolis");
        System.out.println(holder1);
        System.out.println((Integer)holder1.getValue());

        //Fix: Problem 4
        //Holder needs to have the Integer wrapper, which holds a reference
        //to the int primitive variable.
        Holder<Integer> holder2 = new Holder(35);

        //Fix: Problem 5
        //This array is in a Double Wrapper, we must unwrap it as a double
        //then finally as an int.
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);

        int g =  (int) (double)myTemps.get(0);
    }
}
