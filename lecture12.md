# Lecture 12 - More on Exceptions, Intro to Files

## Objectives

* Handling Exceptions (try..catch)
* Exception Hierarchy
* Throwing our own exception (throw and throws)
* Java File class
* nio - Files class
* Streams

## Handling Exceptions (try..catch)

Exception are events in Java that occur when something unexpected goes wrong.

As a starting point we looked at the code:

```java
int value = Integer.parseInt(userInput);
```

The parseInt method throws an exception called `NumberFormatException` when the user input does not hold a number.

How do I know this? I can look that Javadocs for Integer: [javadoc](https://docs.oracle.com/javase/7/docs/api/java/lang/Integer.html) or I can run the application and see the exception and its stack trace.

Either way I can deal with this situation using a try..catch as discussed in your book:

```java
try {
  ing value = Integer.parseInt(userInput);
} catch (NumberFormatException e) {
  System.out.println("Please enter a number and not " + userInput);
}
```

## Exception Hierarchy

There are many different kinds of exceptions in Java. An Exception is just a Java class. You can see the basic hierarchy in the lecture notes below.

## Throwing our own exceptions (throw and throws)

## Java File class

## Java nio - Files class, Paths class, Charset

## Java Streams

## Lecture Slides

![Slide 1](cs120lecture12.001.jpg)
![Slide 2](cs120lecture12.002.jpg)
![Slide 3](cs120lecture12.003.jpg)
![Slide 4](cs120lecture12.004.jpg)
![Slide 5](cs120lecture12.005.jpg)
