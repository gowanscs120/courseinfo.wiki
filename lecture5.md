# Lecture 5 Notes

We started our discussion on Math, String, Input, Output and Decisions in Java.

1. We discussed the basics of doing math.
1. We discussed how to do String parsing.
1. We discussed basic input/output.
1. We discussed how to use if...else statements.
1. We discussed how to do comparisons with objects.

## Math

We talked about how each primitive data type has a corresponding wrapper class.

Example:

```java
int someNumber = 5;

Integer someOtherNumber = new Integer(7);

// can use autoboxing (syntactic sugar)
Integer someFinalNumber = 7;
```

We discussed how these wrapper classes also have static methods (belong to the class) that can help you with basic functionality when working with these data types.

Example:

```java
// convert a string into an int
int someNumber = Integer.parseInt("3");
```

We discussed the various assignment operators: `+=`,`-=`,'\=','*='

Example:

```java
int someNumber = 0;

someNumber += 2;

// is the same as

someNumber = someNumber + 2;
```

## String parsing

Being able to parse out the content from a String object that you want to use is a fact of life.

We looked at some of the ways we can do this.

Strings are indexed starting at 0 (the first character is indexed by 0).

Strings are immutable (cannot be changed). Everytime you call a method that returns a String object you are creating a new String.

Example:

```java
String name = "David, Gowans";

// lets reverse these names to say "Gowans, David"

// first we need to find the index of the comma:
int indexOfComma = name.indexOf(','); // notice the use of single quote to represent a character literal

// now lets get the last name:
String lastName = name.substring(0, indexOfComma); // first index is inclusive, 2nd index is exclusive

// now lets get the first name:
String firstName = name.substring(indexOfComma + 1); // start after the comma and go to the end

firstName = firstName.trim(); // remove any leading/trailing white space

String reversedName = firstName + ", " + lastName;
```

We talked about how to concatenate strings using StringBuilder.

The problem is that if you're continually concatenating Strings together, each time your create a new String object.

This can be a problem for really big Strings like getting ready to write a file.

```java
// instead of this:
String text = "some Text";
text += "some more Text";
text += "some more Text";
text += "some more Text";

// do this:
StrinBuilder sb = new StringBuilder();
sb.append("some Text");
sb.append("some more Text");
sb.append("some more Text");
sb.append("some more Text");
text = sb.toString();
```
## Input/Output

We talked about using Scanner for reading input from System.in and a file.

Examples:

```java
Scanner in = new Scanner(System.in);
String nextLine = in.nextLine(); // use appropriate method here, recommended to use nextLine and do validation on input and convert as needed

// when working with files you will need to use a try..catch - for now just mouse over the error and have eclipse autocomplete the code for you
try {
  File someFile = new File("file.txt"); // file in eclipse root project for now
  in = new Scanner(someFile);
  String nextLine = in.nextLine(); // use appropriate method here, recommended to use nextLine and do validation on input and convert as needed
} catch (Exception e) {
  e.printStackTrace();
}
```
## if..else statements

Quickly reviewed how to do if..else statement in Java and some of the pitfalls.

Essentially use curly braces even when you don't have to.

Examples:

```java
// Will print out "Some number is positive."
Integer someNumber = 5;
if (someNumber >= 0) {
  System.out.println("Some number is positive.");
} else {
  System.out.println("Some number is negative.");
}
```

```java
// if
if ((someNumber < 6) || (someNumber > 0)) {
  System.out.println(someNumber);
} else if (someNumber > 8) {
  if (someNumber > 10) {
    System.out.println("Number too big.")
  } else {
    System.out.println("Medium number.")
  }
} else {
  System.out.println("Number might be negative.")
} // end if else
```

## Comparisons

We learned the diference between comparing primitives and objects.

When using `==` with primitives you are comparing whether or not the values are equal.

When using `==` with objects you are comparing whether or not you are referring to the same object, not whether or not the content of two objects is the same.

This is most apparent with String objects.

Examples:

```java
// Will print "firstName and secondName refer to the same object."
String firstName = "David";
String secondName = "David";
// does not compare content but whether or not firstName and secondName refer to the same object
if (firstName == secondName) {
  System.out.println("firstName and secondName refer to the same object.");
} else {
  System.out.println("firstName and secondName do not refer to the same object.");
}
```

```java
// Will print "firstName and secondName do not refer to the same object."
String firstName = "David";
String secondName = new String("David");
// does not compare content but whether or not firstName and secondName refer to the same object
if (firstName == secondName) {
  System.out.println("firstName and secondName refer to the same object.");
} else {
  System.out.println("firstName and secondName do not refer to the same object.");
}
```

To compare if two Strings have the same representation you must use the `equals`,`equalsIgnoreCase`, or `compareTo` methods on a String object.

Example:

```java
// Will print "firstName and secondName have the same content."
String firstName = "David";
String secondName = new String("David");
// compares for content equality not object equality
if (firstName.equals(secondName)) {
  System.out.println("firstName and secondName have the same content.");
} else {
  System.out.println("firstName and secondName do not have the same content.");
}
```

`equals` and `equalsIgnoreCase` return true or false.

`compareTo` returns an int value and does the lexicographic comparison of two strings.  Think alphabetically. Just be aware that lower case 'a' is differnt than upper case 'A'.

Example:
```java
if ("Gowans".compareTo("Knuth") > 0) {
  System.out.println("Gowans comes after Knuth alphabetically.");
} else if ("Gowans".compareTo("Knuth") < 0) {
  System.out.println("Gowans comes before Knuth alphabetically.");
} else {
  System.out.println("Gowans is the same as Knuth.");
}
```

## Lecture Slides

![slide1](cs120lecture5.001.png)
![slide2](cs120lecture5.002.png)
![slide3](cs120lecture5.003.png)
![slide4](cs120lecture5.004.png)
![slide5](cs120lecture5.005.png)
![slide5](cs120lecture5.006.png)
![slide5](cs120lecture5.007.png)
