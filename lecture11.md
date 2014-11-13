# Lecture 11 Notes

## Topics

1. Class inheritance.
1. Interface inheritance.
1. StringBuilder.

## Class Inheritance

We reviewed class inheritance and what we learned in the previous lecture.
Specifically, we emphasized the definitions and usage for overloading, overriding, and polymorphism.

Example of overriding:
```java
public class Card {

  public String toString() {
    return "string representation of a card";
  }
}
```

All classes *ultimately* inherit from class Object in a class hierarchy. Object has a number of methods. One such method is the `toString()` method. Above is an example of **overriding** where we replace the `toString()` method of an Object. We can still access the Object's `toString()` method using the keyword `super`.

This kind of generalization allow developers to "program in the general".
For example, because an instance of a card has a `toString()` method, and a card is an Object, the `println(Object object)` method definition of the PrintStream class can use `someObject.toString()` to a get a string representation of any object. In other words, the `println(Object object)` method was implemented to work with an instance of any class. Otherwise, it would be up to each individual develop to implement all the detail associated with printing there own instances to the console.

Example of overloading:
```java
public class Company {
  public Employee getEmployee(int employeeId) {
    // ...
  }

  public Employee getEmployee(String employeeName) {

  }
}

```

Overloading is having a method with the same name, but with different parameters either in type, or number, or both. Different return types is insufficient for overloading.

Both overloading and overriding are aspects of polymorphism.
The big picture of polymorphism is to "program in the general" by supplying different implementations of the same method and allow a single interface to multiple types of objects. Overloading and overriding are examples of the first point.

Example of second type:
```java
public class Animal {
  public void printType() {
    System.out.println("I am animal.");
  }
}

public class Frog extends Animal{
  public void printType() {
    System.out.println("I am a frog.");
  }
}

public class Dog extends Animal {
  public void printType() {
    System.out.println("I am a dog.");
  }
}

public class Main {
  public static void main(String[] args) {
    Animal someAnimal = new Frog();
    someAnimal.printType();
  }
}
```

The above program will print `I am a frog.`. Although the compile time type of someAnimal is an Animal, the runtime type is a Frog. Java will run the correct method of the runtime type.

These are powerful concepts of inheritance, that allow a develop to "program in the general" which creates programs that are extensible and modular.

## Interface Inheritance

The point of Interface inheritance is again to allow developers to "program in the general". The big picture of a java **interface** is that it is a contract that dictates what methods the **implementing** class must have.

There are two main aspects that I want you to understand about interface inheritance:

1. Using a predifined java **interface** to add additional usability to your code.
1. Always use the interface name instead of a class name to declare variables for variables and method return types.

Example of the first point:
```java
public class Card implements Comparable<Card> {

  public Card(int value) {
    this.value = value;
  }

  public int compareTo(Card card) {
    if (this.getValue() > card.getValue()) {
      return 1;
    } else if (this.getValue() < card.getValue()) {
      return -1;
    } else {
      return 0;
    }
  }

  public int getValue() {
    return value;
  }

  private int value;
}
```

Here we have implemented the java **interface** `Comparable<Card>` which requires that you have a method called `compareTo(Card card)`. The `Comparable` interface can be typed to any class and is used to return an integer value that tells how one object compares to another. Usually 0 is used to mean that two objects evaluate to the same thing (not the same object).

This allows us to do all kinds of things like sorting a list:
```java
public class Main {
  public static void main(String[] args) {
    List<Card> cards = new ArrayList<Card>();
    cards.add(new Card(9));
    cards.add(new Card(3));

    Collections.sort(cards);
  }
}
```

This will sort the cards in the order of value 3,9. This can be used with anything that implements `Comparable`. Additionally, notice how I defined the varibale cards. The compile time type is an inteface `List<Card>` not an `ArrayList<Card>`.

## StringBuilder

Every time you want to concatenate two strings together, a very common task, you create a new String. If you were to do this extensively this would create a large amount of String objects. To address the issue and provide a greater amount of flexibility you can use an instance of class StringBuilder.

Example:
```java
StringBuilder stringBuilder = new StringBuilder();
stringBuilder.append("add some string");
stringBuilder.append("add another string");
// ... add many strings together
// when you're done
String resultingString = stringBuilder.toString();
```
