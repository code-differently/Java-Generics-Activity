// Read: Problem 6
public class Holder<Type> {

    // Read: Problem 7
    //Declares a private variable named t
    //that stores the value passed into the Holder object
    private Type t;

    // Read: Problem 8
    // The constructor for the Holder class.
     // Receives a value and stores it in variable t.
    public Holder(Type t) {
        this.t = t;
    }

    // Read: Problem 9
    // Method returns value stored in Holder.
    public Type getValue() {
        return t;
    }

    // Read: Problem 10
    @Override
    // This method converts Holder into a readable String, display the contents stored inside Holder
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }
}
