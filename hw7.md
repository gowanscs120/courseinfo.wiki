# Homework 7 - Inheritance (50 points)

## Objectives

* All the usual object oriented structures (instance variables, methods, constructors, etc...)
* Class Inheritance and Interface Inheritance
* Exceptions

## Problem

You will write a checkout system to support a Dessert Shop which sells candy by the pound, cookies by the dozen, ice cream, and sundaes.

## Setup

* Create a new Java project in eclipse named `pipelineid-hw7`.
* Create a new package in the project named `edu.sbcc.hw7`.
* Follow the instruction below for supporting files.
* Create any necessary classes as stated below.

## Assignment

You will implement an inheritance hierarchy of classes derived from a `DessertItem` abstract superclass.

The `Candy`, `Cookie`, and `IceCream` classes will be derived from the `DessertItem` class.

The `Sundae` class will be derived from the `IceCream` class.

You will also write a `Checkout` class which maintains a list of DessertItems.

### The DessertItem Class

* The DessertItem class is an abstract superclass from which specific types of DessertItems can be derived.
* It contains only one data member, a *name*.
* It also defines a number of methods.
* All of the DessertItem methods except the getCost() method are defined in a generic way in the file, [DessertItem.java](DessertItem.java).
* The `getCost()` method is an abstract method that is not defined in the DessertItem class because the method of determining the costs varies based on the type of item.
* **DO NOT CHANGE** THE methods, constructor, and instance variable in the DessertItem.java file! You may add methods, and implement interfaces if you so choose.

### The DessertShoppe Class

* The `DessertShoppe` class is also provided for you in the file, [DessertShoppe.java](DessertShoppe.java).
* It contains constants such as the tax rate as well the name of the store, the maximum size of an item name and the width used to display the costs of the items on the receipt.
* Your code should use these constants wherever necessary!
* The `DessertShoppe` class also contains the `cents2dollarsAndCents` method which takes an integer number of cents and returns it as a String formatted in dollars and cents. For example, 105 cents would be returned as "1.05".
* The `DessertShoppe` class also contains the `padString` method which will take a string and add empty spaces to the right side of the string to format the receipt.
* DO NOT CHANGE THE DessertShoppe.java file! Your code must work with this class as it is provided.

### The Derived Classes

* All of the classes which are derived from the `DessertItem` class must define a constructor.
* Please see the provided Hw7Tests class, [Hw7Tests.java](Hw7Tests.java), to determine the parameters for the various constructors.
* Each derived class should be implemented by creating a file with the correct name, eg., Candy.java.

* The `Candy` class should be derived from the `DessertItem` class. A Candy item has a *weight* and a *price per pound* which are used to determine its cost. For example, 2.30 lbs. of fudge @ 89 cents/lb. = 205 cents. The cost should be rounded to the nearest cent.

* The `Cookie` class should be derived from the `DessertItem` class. A Cookie item has a *number* and a *price per dozen* which are used to determine its cost. For example, 4 cookies @ 399 cents /dz. = 133 cents. The cost should be rounded to the nearest cent.

* The `IceCream` class should be derived from the `DessertItem` class. An IceCream item simply has a *cost*.

* The `Sundae` class should be derived from the `IceCream` class. The cost of a Sundae is the *cost of the IceCream* plus the *cost of the topping*.

### The Checkout Class

* The `Checkout` class, provides methods to *enter dessert items* into the cash register, *clear* the cash register, get the *number of items*, get the *total cost* of the items (before tax), get the *total tax* for the items, get a String representing a receipt for the dessert items, and sort the current list of items in the register.
* The `Checkout` class must use an `ArrayList` to store the DessertItems.
* The total tax should be rounded to the nearest cent.
* You can see what the various method signatures in the respective unit tests provided in Hw7Tests.java.

### Testing

* Please see the provided Hw7Tests class, [Hw7Tests.java](Hw7Tests.java), to determine the parameters for the various constructors. The tests will be broken until you get all your boiler plate code out of the way.

* You will need to add the Junit4 Library to the build path per usual.

* You can run the tests by right clicking the file in eclipse and run as Junit Test.

* A GUI based driver, CheckoutGUI.java, is also available for testing. Your code must compile and run with both the Hw7Tests and CheckoutGUI classes!

* You can run the GUI by right clicking the file in eclipse and run as Java Application.

### The CheckoutGUI:

* It allows a user to press a button to enter the type of the DessertItem.
* The appropriate text fields are then enabled so that the user can enter the name and other information for the item.
* All monetary amounts must be entered as an integer number of cents, ie., 100 instead of 1.00.
* Pressing the Enter button enters the item into the cash register.
* Pressing the Total button displays a receipt and clears the cash register in preparation for the next transaction.

## Turn-in

1. Archive your entire eclipse project and submit in moodle.
1. You should have at a minimum the following java files:
  * IceCream.java
  * Sundae.java
  * Candy.java
  * Checkout.java
  * Cookie.java
  * DessertItem.java (possibly added to, but none of the provided code changed)
  * CheckoutGUI.java (does not need to be changed)
  * DessertShoppe.java (does not need to be changed)
  * Hw7Test.java (does not need to be changed)

## Grading

* Grading is dictated by the points in the unit tests.
* A class which does not compile and run with the provided classes will receive 0 points.
* Points can be deducted for "cheating" the unit tests, poor variable names, and lack of comments.
* I provided one test as an extra credit option, to sort the current list of items entered in the register by name.

## Hints

* Although it is not graded in this assignment, my hope is you see the value of thinking through the problem using UML. I suggest you map out your basic attributes, behaviors, classes, and their relationships in UML before getting started coding.
* Use code generation both via UML, and the unit tests in eclipse. It will help get all the boiler plate code out of the way.
* For the required sort, you do not need to implement your own sort. Think Comparable interface.
* The extra credit sort is a bit trickier, and I did not show you in class how to change the sorting mechanism dynamically. That's why its extra credit. Do not attempt the extra credit until you have everything else complete and ready to turn in.

## List of provided files for download

* [Hw7Tests.java](Hw7Tests.java)
* [CheckoutGUI.java](CheckoutGUI.java)
* [DessertItem.java](DessertItem.java)

## References

* Original assignment, code, and documentation accredited to [http://www4.ncsu.edu/~spbalik/java/2_HW.html](http://www4.ncsu.edu/~spbalik/java/2_HW.html)
