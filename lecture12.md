# Lecture 12 Notes

## Topics

1. Homework Review - Inheritance
1. Exceptions
1. Files

## Homework Review - Inheritance

We discussed homework 6. I did give everyone full credit who got all their unit tests passing. However, I wanted to point out a couple of errors that were made even though the tests passed.

1. DRY - Don't Repeat Yourself. You want to be able to reuse code.
When one class inherits from another, use your parent class methods when possible. In the homework assignment there was no need to rebuild the entire String returned by a Student's toString() method.

  ```java
  public class Student extends Person {

    // better solution
    public String toString() {
      return super.toString() + "whatever is new";
    }

    // weaker solution
    // public String toString() {
    //   return this.getName() + "whatever is new";
    // }
  }
  ```

2. Much more importantly I saw the occasional MAJOR misunderstanding of Inheritance. The following implies both a "has a" and an "is a" relationship between Person and Student. There is no need for a Student to have an instance variable of type Person. A Student is a Person and inherits all the attributes and behaviors of a Person.

```java
public class Student extends Person {

  public Student(Person student) {
    this.student = student;
  }


  private Person student;
}
```

## Exceptions

Exceptions are a Java mechanism for dealing with **EXCEPTIONAL** behavior. It should not be used to control logic, or any other circumstances other than **EXCEPTIONAL** behavior. Exceptional behavior means occurrences that are unexpected or that happen only rarely.

In Java there are two kinds of exceptions:

1. Checked exceptions(class Exception) - the developer is forced to deal checked exceptions in the code or the code will not compile; usually used for Input/Output.
1. Unchecked exceptions(class RuntimeException) - the developer can choose to deal with them or not, the code will compile either way.

There are many exceptions that extends one of these two types. You can review your book to see the Java exception hierarchy.

When an exception is "thrown" by some method call like `Integer.parseInt("a")`, you can deal with the exception in two ways:

1. Use the `throws` keyword on your method declaration to pass the exception up to the caller of your method where the exception is happening.
1. Use a `try...catch` block to deal with the exception then and there.

The general rule of them is to use `throws` if the application can recover from the exception and use the `try...catch` block if it can't.

**You should never use `throws` on your main(String args[]) method.**

Example of using `throws`:

```java
public int handleUserInput(String someString) throws NumberFormatException {
  return Integer.parseInt(someString);
}
```

Example of using `try...catch` block:

```java
public int handleUserInput(String someString) {
  int numberToReturn = -1;
  try {
    numberToReturn = Integer.parseInt(someString);
  } catch (NumberFormatException exception){
    System.out.println("Your string must be a valid number");
    exception.printStackTrace();
  }
  return numberToReturn;
}
```

You can lookup what exception is thrown by a method call by reading the java docs for that method.

## Files

I showed you two methods for reading and writing files in Java that are not covered in your book:

Reading:

```java
List<String> linesInFile = Files.readAllLines(Path.get("someFile.txt"), StandardCharsets.UTF_8);
```

Writing:

```java
List<String> lines = new ArrayList<String>();
lines.add("hello");
lines.add("world");

try {
	Files.write(Paths.get("output.txt"), lines, StandardCharsets.UTF_8);
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
```

I quickly compared these methods to the book methods using Scanner and PrintWriter. You are responsible for these as well.

We then quickly covered the concept of Streams and their power. The above methods are only for working with text files. You also have the ability to work with Byte streams for copying non-text files, compressing files, encrypting files, and transferring files over a network.
