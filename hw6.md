# Homework 6 - Introduction to Inheritance. (20 Points)

## Objectives

1. Understand the basics of class inheritance.
1. Sub-classes and Super-classes
1. Method overriding.
1. Object class methods (toString).
1. Inheritance and UML.

## The problem

You are going to make some classes to learn the basics of inheritance.
Specifically you are going to model an Employee, a Manager, and an Executive, where an Executive "is a" Manager and a Manager "is an" Employee.

## Setup

1. Create a new Java Project in Eclipse.
The name of the project should follow our typical standard pipelineid-hw6.
Example: `adgowans-hw6`
1. Create a package called `edu.sbcc.hw6`

## Assignment

1. See the requirements below and make a UML diagram for the assignment which should be called "uml.jpeg", and should be copied into the root of the project **before doing any coding**. You may have run out of space in you GenMyModel so you can delete any old objects you are not using.
1. Code up your solution as stated below.
1. Create JUnit tests for your classes and methods in a class called "HW6Tests".


* Make a class Employee with a name and a salary.
* Make a class Manager inherit from Employee.
* Add an instance variable, named department, of type String.
* Supply a method toString that prints the manager's name, department, and salary.
* Make a class Executive inherit from Manager.
* Supply appropriate toString methods for all classes.
* Supply a constructor for each class that has all instance variables as parameters.
* Supply a JUnit test program that tests these classes and methods.
* All variables declared in your tests should have a compile type of "Employee".

## Hints

* Here is a link to a basic JUnit tutorial in-case you have trouble getting started with your tests: [junit tutorial](http://www.vogella.com/tutorials/JUnit/article.html)
* You can refer to your past assignments and labs to look up how I wrote tests.

## Turn-in

1. Archive your entire eclipse project with your UML.

## Grading

1. 5 points for UML and unit tests.
1. 5 points for Employee class.
1. 5 points for Manager class.
1. 5 points for Executive class.
