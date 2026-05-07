// Read: Problem 6
public class Holder<Type> { // generic class, <Type> is the type parameter - a placeholder for any type

    // Read: Problem 7
    private Type t; // field that stores the value, its type matches whatever Type was passed in

    // Read: Problem 8
    public Holder(Type t) { // constructor that takes a value of Type and stores it
        this.t = t; // this. assigns the parameter to the field
    }

    // Read: Problem 9
    public Type getValue() { // getter that returns the stored value as whatever Type was used
        return t; // returns the stored value
    }

    
    // Read: Problem 10
    @Override
    public String toString() { // overrides toString so printing a Holder shows something useful
        return "This is a Holder that contains: {" + t + '}'; // concatenating the string together 

    // Summary: Holder is a generic class that can hold one value of any type.
    // Using <Type> as a placeholder means one class works for String, Integer, or anything else.
    // It stores a value, lets you retrieve it with getValue(), and prints a readable description.
}
