# Lab 3

## Goals

1. UML - Genmymodel
1. Defining Classes
1. Defining Instance Variables
1. Defining Methods
1. Defining a Constructor
1. Instantiating an instance of your Class (making an object)
1. Writing Tests
1. Debugging

## Setup

1. Create an account on [GenMyModel](https://dashboard.genmymodel.com/).
1. Open eclipse.

## Assignment

Implement a class Car with the following properties:

  * A car has a certain fuel `efficiency` (measured in miles/gallon) and a certain amount of `fuel` in the gas tank.
  * The efficiency is specified in the constructor, and the initial fuel level is 0.
  * A car can `drive` a certain distance based on the efficiency and that amount of fuel in the tank.
  * You should be able to get the current amount of fuel in the tank and add fuel to the tank.

You may assume that the drive method is never called with a distance that consumes more than the available gas.

Supply a CarTester class that tests all methods.

### Part 1 - UML (attribute and behaviors)

1. Login to [GenMyModel](https://dashboard.genmymodel.com/).
1. Create a `project` for the class named `cs120` that is `public`.
1. Click on `Open in Editor`. (Will open a new tab or editor).
1. Model your `Car` class with attributes and behaviors in the editor as in class.

### Part 2 - Implementation

1. Create a project titled `{pipeline id}-lab3`.
1. Create a package titled `edu.sbcc.lab3`.
1. Implement your `Car` class inside the newly create package.
1. All instance variables should be private.

### Part 3 - Testing

1. Add a new class called `CarTester` inside `edu.sbcc.lab3`.
1. Write tests for your methods.
1. Tests should print out an `expected` value and the `actual` value.
1. Your tests should test two different `Car` objects.

## Debugger

1. Play with the debugger.
1. Try stepping into your constructor.
1. Try step return out of your constructor.
1. Try stepping into your methods.
1. Try step return out of your methods.
1. Try step over on your various method calls on your two different `Car` objects and watch their instance variables change.
1. If you're still stuck using the debugger here are some reference tutorials: [eclipse debugger tutorial.](http://eclipsetutorial.sourceforge.net/debugger.html)

## Turn-in

Use the export and turn-in method from lab 1 to submit your assignment when you are done playing around. You must export an image of your UML and drop it in the root of your project folder before archiving your project, by right clicking your UML diagram and selecting export JPEG.
