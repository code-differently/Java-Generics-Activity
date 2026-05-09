import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        //Read: Problem 1
        List<Integer> myAges = new ArrayList<>();

        //Read: Problem 2
        Integer x = 22;
        System.out.println(x);

        //Read: Problem 3
        myAges.add(x);
        myAges.add(Integer.valueOf(25));
        myAges.add(27);

        //Read: Problem 4
        int a = myAges.get(2);
        System.out.println(a);

        //Read: Problem 5
        Holder<String> myHolder = new Holder("Portland");
        System.out.println(myHolder);

    }
}

/*
SUMMARY:
This file walked me through the basics of generics and how boxing and
unboxing actually work in Java. Problem 1 showed me how to declare a
generic List that only accepts Integer objects. Problem 2 showed boxing,
which is wrapping a primitive int into an Integer wrapper object.
Problem 3 showed three different ways to add values to the list: passing
an already boxed Integer, using Integer.valueOf() explicitly, and passing
a raw int and letting Java autobox it automatically. Problem 4 showed
unboxing, which is pulling an Integer out of the list and assigning it
to a primitive int. Java handles that conversion on its own. Problem 5
introduced the Holder class and showed how generics work with custom
classes. Holder<String> tells the compiler this Holder will only hold
Strings. The output of this file is:
22
27
This is a Holder that contains: {Portland}
*/