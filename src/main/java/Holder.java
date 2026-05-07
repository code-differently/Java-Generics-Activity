// Read: Problem 6
// Defines a generic class where Type is a placeholder for the data type it stores.
public class Holder<Type> {

    // Read: Problem 7
    // Stores one value of whichever type is used when Holder is created.
    private Type t;

    // Read: Problem 8
    // Constructor receives a value and stores it in the field.
    public Holder(Type t) {
        this.t = t;
    }

    // Read: Problem 9
    // Returns the stored value using the same generic type.
    public Type getValue() {
        return t;
    }

    // Read: Problem 10
    // Builds a readable text description of the Holder and its value.
    @Override
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }

    // Output behavior note:
    // This class itself does not print output, but when printed from another class,
    // toString() returns: This is a Holder that contains: {value}

    // Summary:
    // Holder is a reusable generic container that can safely hold one value of any
    // reference type while preserving compile-time type checking.
}
