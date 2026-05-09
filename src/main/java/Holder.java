// Read: Problem 6
public class Holder<Type> {

    // Read: Problem 7
    private Type t;

    // Read: Problem 8
    public Holder(Type t) {
        this.t = t;
    }

    // Read: Problem 9
    public Type getValue() {
        return t;
    }

    // Read: Problem 10
    @Override
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }
}

/*
SUMMARY:
Holder is a generic class. The <Type> in the class declaration is a type
parameter that gets swapped out for a real type when you actually use it.
So Holder<String> makes Type equal String everywhere in the class, and
Holder<Integer> makes Type equal Integer. Problem 6 showed what a generic
class declaration looks like. Problem 7 showed a field declared using the
generic type, so whatever Type ends up being, t will be that same type.
Problem 8 is the constructor taking in a value of that generic type and
storing it. Problem 9 returns the stored value back as that same type.
Problem 10 overrides toString() so when you print a Holder object you
get something readable instead of a raw memory address. The purpose of
this class is to be a reusable container that can hold any type of object
without rewriting the class for each one.
*/