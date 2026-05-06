// Read: Problem 6
// The declaration for a wrapper class for a polymorphic object.
public class Holder<Type> {

    // Read: Problem 7
    // Creates a private instance variable named t that can hold an object of the type specified by the generic type parameter Type.
    private Type t;

    // Read: Problem 8
    // A constructor for the Holder class that takes a parameter of the type specified by the generic type parameter Type and assigns it to the instance variable t.
    public Holder(Type t) {
        this.t = t;
    }

    // Read: Problem 9
    // A method named getValue that returns the value stored in the instance variable t, which is of the type specified by the generic type parameter Type.
    public Type getValue() {
        return t;
    }

    // Read: Problem 10
    // An overridden toString method that returns a string representation of the Holder object, including the value stored in the instance variable t.
    @Override
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }
}
