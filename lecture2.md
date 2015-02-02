# Lecture 2 Notes

We started our conversation on objects by looking at how we use objects:

The emphasis was on:

1. the `new` keyword
1. data types - reference vs primitive
1. calling a constructor
1. methods
1. examples of using objects

## The `new` keyword

When we create an object we must insatiate an instance of a class of objects (the blue print).

To do this we use the `new` keyword.

```java
String firstName = new String("David");
```

## data types - reference vs primitive

```java
int age = 5;
```

The above declares a variable named `age` with a primitive data type of `int` meaning that the variable `age` can only hold an `int`. We then assign the value 5 to the variable `age`.

```java
String firstName = new String("David");
```

The above code declares a variable named `firstName` with a reference data type of `String` meaning that variable `firstName` can refer only to a `String`.

Note that reference data types like `String` are classes. `String` is a class that comes with Java. We will later learn to define our own classes.

Any class is a reference type and can have a variable declared with the reference type of the class name.

Such variables refer to `null` meaning nothing or an instance of that class (an object) that we create with the `new` keyword.

In contrast primitive data types can only hold values. Primitive data types include `char`,`boolean`,`int`,`double`,`float`.

`char` holds a character. A character literal is enclosed in single quotes.

`boolean` holds true or false. A boolean literal is either `true` or `false`.

`int` holds an integer value.

`double` holds a floating point value. This is the typical floating point value type in Java.

`float` holds a floating point value of less precision than `double`.

## calling a constructor

A constructor is only called when we instantiate an instance of a class (build an object).

```java
String firstName = new String("David");
```

In the code above we first use the `new` keyword to create an object. What follows the `new` keyword is a call to a String constructor. The constructor has the same name as the class that we are instantiating an instance of.

A class can have many differenet constructors differentiated by the type and number of parameters each constructor can take.

Above we are calling the String constructor that takes a single String literal as an argument.

## methods

We call methods on objects. These are the "behaviors" of an object.

```java
String firstName = new String("David");
String cleanedStringFirstName = firstName.substring(3);
```

Above we are calling the `substring` method on the `firstName` object and pass an argument of 3 to the method. This returns a new String object: "id".

Methods can take parameters and may or may not return a value.

## Examples of Using objects from lecture

```java
int someNumber = 3;
double doublePointNumber = 4.0;
float floatingPointNumber = 3.5f;
```

```java
String firstName = new String("David");
String lastName = new String("Gowans");
String cleanedStringFirstName = firstName.substring(3);
System.out.println(cleanedStringFirstName);
String cleanedStringLastName = lastName.substring(2);
System.out.println(firstName.substring(2));
System.out.println(cleanedStringLastName);
```

```java
JFrame frame = new JFrame();
frame.setVisible(true);
frame.setSize(200, 200);
```

```java
Random generator = new Random();
System.out.println(generator.nextInt(4));
```

## Reference Slides from lecture 2:

![Intro](lecture2slides.001.png)
![Phases](lecture2slides.002.png)
![Procedure/Functions](lecture2slides.003.png)
![Objects](lecture2slides.004.png)
![Why](lecture2slides.005.png)
