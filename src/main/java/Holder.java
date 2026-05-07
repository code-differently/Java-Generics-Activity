// Read: Problem 6
// This creates a generic class named Holder.
// <Type> means the class can store any data type
// such as String, Integer, Double, etc.
public class Holder<Type> {

    // Read: Problem 7
    // This declares a private variable named t
    // that stores the value passed into the Holder object.
    private Type t;

    // Read: Problem 8
    // This is the constructor for the Holder class.
    // It receives a value and stores it in variable t.
    public Holder(Type t) {
        this.t = t;
    }

    // Read: Problem 9
    // This method returns the value stored in the Holder.
    public Type getValue() {
        return t;
    }

    // Read: Problem 10
    // This method converts the Holder object into a readable String.
    // It will display the contents stored inside the Holder.
    @Override
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }
}
