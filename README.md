# Java Generics Activity

## Step 1: Research

A few terms you should know. Research definitions for the following terms if you are unfamilar with them.

- Generics allow classes, interfaces, and methods to work with different data types while providing type safety. Benefits: compile-time type checking, no explicit casting, reusable code, safer collections.
Without generics:
Example:
ArrayList list = new ArrayList();
list.add("Hello");
String s = (String) list.get(0);

With generics:
Example
ArrayList<String> list = new ArrayList<>();
list.add("Hello");
String s = list.get(0);
--------------------------
- Type parameters are placeholders for data types in generics.
Common symbols:
T → Type
E → Element
K → Key
V → Value

Example:

class Box<T> {
    T value;

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}
Usage:

Box<String> box = new Box<>();
box.setValue("Java");
String value = box.getValue();

-------------------------
- Boxing: is converting a primitive type into its corresponding wrapper object manually.

Example:

int num = 5;
Integer obj = Integer.valueOf(num);

Primitive → Object
----------------------
- Unboxing

Unboxing converts a wrapper object back to a primitive type manually.

Example:

Integer obj = Integer.valueOf(10);
int num = obj.intValue();

Object → Primitive
----------------------------

- Autoboxing is automatic conversion from primitive to wrapper class by Java.

Example:

int num = 20;
Integer obj = num;   // Autoboxing

Java automatically uses:

Integer.valueOf(num)
----------------------------
- Wrapper classes convert primitive data types into objects.
Primitive   Wrapper Class
byte        Byte
short       Short
int         Integer
long        Long
float       Float
double      Double
char        Character
boolean     Boolean

Example:
Integer num = 100;Double price = 25.5;

Why wrappers are useful: Collections require objects, Utility methods available, Used in generics

----------------------------------
Diamond Operator (<>)
Introduced in Java 7.
The diamond operator lets Java infer generic types automatically.
Without diamond operator:
ArrayList<String> list = new ArrayList<String>();
With diamond operator:
ArrayList<String> list = new ArrayList<>();
Benefits: Cleaner code, Less repetition, Better readability
----------------------------
Quick Summary Table
Concept               Purpose
Generics              Type-safe reusable code
Type Parameters.      Placeholder for types
Boxing                Primitive → Wrapper object
Unboxing              Wrapper object → Primitive
Autoboxing            Automatic primitive → object conversion
Wrapper Classes       Object versions of primitives
Diamond Operator      Simplifies generic syntax
-----------------------------


## Step 2: Read

Read the code examples provided for you in `Read.java` and `Holder.java` and perform the following steps on each problem:

1. Write comments stating what each line of code is doing.
1. Determine what the output of the code is.
1. Summarize the purpose of the code based on what it does and what it produces.

## Step 3: Write

Implement solutions for each problem in `Write.java`.

## Step 4: Fix

Read the code in `Fix.java`. Each problem has one or more bugs that you will need to fix. For each bug you find, perform the following actions:

1. Comment what the bug is and how you found it. If it is a syntax issue, copy the error message the IDE is providing
1. Correct the bug

## Step 5: Create

Design and implement solutions for the problems in `Create.java`.

## Step 6: Review

Find a friend and review each other's solutions to step 5.

## Submission

Push your changes to your GitHub repo.
