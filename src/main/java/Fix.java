import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        //Fix: Problem 1
        List<String> v = new ArrayList<>();
        v.add("test");
        String i = v.get(0);

        //Fix: Problem 2
        List<Double> myNumbers = new ArrayList<>();
        myNumbers.add(3.14);

        //Fix: Problem 3
        Holder<Integer> holder1 = new Holder("Indianapolis");
        System.out.println(holder1);
        System.out.println(holder1.getValue());

        //Fix: Problem 4
        Holder<Integer> holder2 = new Holder<>(35);
        System.out.println(holder2);

        //Fix: Problem 5
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        Double g = myTemps.get(0);
        System.out.println(g);
    }
}
