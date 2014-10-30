# Homework 6 - Practice with Inheritance (30 points)

## Objectives

* Practice with the Fundamentals of Inheritance

## The problem

This homework assignment consists of two problems.

### Problem 1

Implement a superclass Person. Make two classes, Student and Instructor, that inherit from Person.
A person has a name and a year of birth. A student has a major, and an instructor has a salary.
Write the class declarations, the constructors, and the methods toString for all classes.
The public interface and general setup are provided below along with the unit tests used for grading.

### Problem 2

Make a class Employee with a name and salary. Make a class Manager inherit from Employee.
Add an instance variable, named department, of type String.
Supply a method toString that prints the manager's name, department, and salary.
Make a class Executive inherit from Manager.
Supply appropriate toString methods for all classes.
Supply a test program that tests these classes and methods.
The public interface and general setup are provided below along with the unit tests used for grading.

## The UML

![problem 1 UML](hw6prob1.png)
![problem 2 UML](hw6prob2.png)

## Setup

1. Create a new Java Project in Eclipse.
The name of the project should follow our typical standard {First Initial}{Middle Initial}{Last Name}-hw6.
Example: `adgowans-hw6`
1. Create a package called `edu.sbcc.hw6.one`
1. Create a package called `edu.sbcc.hw6.two`
1. Create a package called `edu.sbcc.hw6.grade`
1. Download the following file and copy it into the package `edu.sbcc.hw6.grade`
  * [Grader.java](Grader.java)
1. Resolve any compile errors with respect to `@Test` as in homework 3 by mousing over the first occurrence of `@Test` and adding JUnit to the build path.
1. There will continue to be compile errors until you start implementing the solutions to Problem 1 and Problem 2.
1. Implement your solution to problem 1 inside the package `edu.sbcc.hw6.one`.
1. Implement your solution to problem 2 inside the package `edu.sbcc.hw6.two`.
1. Your final grade will be printed when you run the tests.
1. Zip up your eclipse project and submit it on Moodle 2.
