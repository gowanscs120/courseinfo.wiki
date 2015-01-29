# Lecture 1 Notes

The first lecture provided an overview of the course by walking through an example of solving a problem in Java.

We will be tackling problems in Java to enforce object-oriented design and programming.

By the end of the course you should understand how to:

1. Approach a problem from an object-oriented perspective.
1. Design a solution to the problem using UML - Unified Modeling Language.
1. Code up your solution in Java.

## Assessment Quiz

You were given a short assessment in order to establish what you are expected to know for this course:

1. What is a variable?
  A variable is a named location in memory where data can be stored.
  I like to think of variables as a box that can hold a value. We can put some masking tape on the front of the box and give it a label.
1. What is a data type?
  This is a little more abstract and if you come from a dynamic language may be a little unclear.
  A data type is the kind of a data you are working with: whole numbers, floating point numbers, characters, and strings are examples of data types.
1. Write an if ... else statement in any language.
  An if ... else statement in programming is a way to control the flow of your program.
  If some condition is true then execute some code, otherwise execute some different code.

  Example:

  ```java
  if (age >= 21) {
    System.out.println("I can legally drink in the US.");
  } else {
    System.out.println("I can not legally drink in the US but I may be able to go to war.");
  }
  ```
1. Write a while loop in any language.
  Loops are constructs in programming to do something over and over again.
  A counter controlled while loop requires three things: initialization of your counter, breaking condition, and incrementation.

  Example in Java of a loop that will print `3, 4,`:

  ```java
  int count = 3;
  while (count < 5) {
    System.out.print(count);
    System.out.print(", ");
    count = count + 1;
  }
  ```

1. In any language or pseudo code or diagram, create an array and load the first cell with 100, teh second cell with 50, and the third cell with -80.

  ```java
  int[] someArray = new int[3];
  someArray[0] = 100;
  someArray[1] = 50;
  someArray[2] = -80;
  ```
Any exposure to the above concepts is sufficient.
We will quickly be covering how these things work in Java.

## Peanut Butter and Jelly Sandwich

We walked through a problem of how to build a peanut butter and jelly sandwich.

The problem:

  ![PBJ Problem](cs120lecture1.002.jpg)

We list out the nouns and verbs:

  |Nouns        |Verbs  |
  |:----:       |:-----:|
  |peanut butter|spread |
  |bread        |       |
  |jelly        |       |

I asked the class for some examples of other attributes and was given: `flavor` and `brand`.

We created the boxes divided into three sections (UML) and fill them in by putting each noun at the top of its own box, or making it an attribute of a class by putting in an existing box. Attributes go in the middle layer of a box.
We assign the verbs in the the bottom layer of a box representing a behavior of some object.

  ![UML](cs120lecture1.003.jpg)

We code up each box as a class with attributes and behaviors:

```java
// ALL classes must start with an upper case letter
public class Jelly {

  // Behaviors are methods
	public void spread() {

	}

  // attributes are instance variables
	private String flavor = "Strawberry";
	private String brand = "GIF";
}
```

In order to use the object we must instantiate it somewhere else:

```java
// instantiate an instance of the Jelly class
Jelly davidsJelly = new Jelly();
// davidsJelly is now an object of type Jelly

// we can now access this objects public behaviors and attributes
// using the dot operator
davidsJelly.spread();
```

All Java applications must minimally have a class with a special main method:

```java
public class Main {

  // special method that is the entry point for all Java applications
  public static void main(String[] args) {
    Jelly davidsJelly = new Jelly();
    davidsJelly.spread();
  }

}
```

## Syllabus

We then finished up by going over the mechanics of the course.
You can refer to the course syllabus [here](Syllabus).

## Reference Slides from lecture 1:

![Intro](cs120lecture1.001.jpg)
![Problem](cs120lecture1.002.jpg)
![UML](cs120lecture1.003.jpg)
![Code](cs120lecture1.004.jpg)
![Summary](cs120lecture1.005.jpg)
