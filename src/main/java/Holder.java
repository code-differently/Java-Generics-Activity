// Read: Problem 6
public class Holder<Type> {

    // Declares a generic instance variable named t.
    // The variable can store any data type specified when the object is created.
    private Type t;

   // Constructor for the Holder class.
    // Receives a value of type Type and stores it in variable t.
    public Holder(Type t) {
        this.t = t;
    }

  
    // Getter method that returns the value stored in t.
    public Type getValue() {
        return t;
    }

     // Overrides Java's default toString() method.
    // Returns a formatted String describing what the Holder contains.
    @Override
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }
}
/*Output of the Code

Using this Holder class with the earlier Read class:

Holder<String> myHolder = new Holder("Portland");
System.out.println(myHolder);

The output becomes:

This is a Holder that contains: {Portland}

So the full program output is:

22
27
This is a Holder that contains: {Portland}

Purpose of the Code

The code demonstrates:
Generics by creating a reusable class that can store any data type
Wrapper classes, autoboxing, and unboxing using Integer
How Java collections store typed objects safely
How overriding toString() changes object output formatting

The Holder<Type> class acts as a reusable container that can hold different kinds of data while maintaining type safety.*/