# Lecutre 11 - More on Interface Inheritance

## Objectives

* Deeper look at interface inheritance
* Compareable
* Collections.sort
* Programming to the Interface
* Programming in the General - Using Polymorphism
* Example Use Case

## Level 1 - Using Compareable Interface to Sort Objects

Fundamentally an interface is just a contract between the interface the implementing class.

In other words, the class that `implements` an interface guarantees that it will have the methods defined by the interface.

Example:

If I give you the interface:

```java
public interface Gradeable {
  void grade();
}
```

And I ask you to create a class Assignment that "is" Gradeable I would expect you to provide:

```java
public class Assignment implements Gradeable {
  public void grade() {
    // implementation goes here
  }
}
```

The UML representation of interface inheritance is just like class inheritance except the line is dotted:

![Inteface UML](interfaceUML.jpg)

This can be read as an "Assignment" "is a" "Gradeable" or more grammatically correct: An "Assignment" is "Gradeable".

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

## Level 2 - "is a" relationship

## Level 3 - Why? - A walkthrough

## Level 4 - Ultimate Goal - Programming in the General (Abstract class vs Interface)

## Lecture Slides

![Slide 1](cs120lecture11.001.jpg)
![Slide 2](cs120lecture11.002.jpg)
![Slide 3](cs120lecture11.003.jpg)
![Slide 4](cs120lecture11.004.jpg)
![Slide 5](cs120lecture11.005.jpg)
![Slide 6](cs120lecture11.006.jpg)
