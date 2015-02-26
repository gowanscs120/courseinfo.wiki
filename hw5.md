# Homework 5 - Implementing the Address Book (50 points)

## Objectives

* More practice with classes and objects and using them together to solve a problem
* Practice with decisions in Java
* Practice with loops in Java
* Practice with Lists in Java
* Introduction to Hash Maps

## The problem

We want to build an Address Book application to manage our contacts (think Outlook or Gmail).

* Our Address Book application will consist of an Address Book and Contacts.
* Each Contact can have a first name, last name, phone number, email address, and any number of custom fields.
* The Contact class must have a toString() method that provides a string representation of a contact.
* The Address Book will support the following features:
  * get the current contact from the address book (the address book keeps track of what the current contact is)
  * add a contact to the address book
  * delete the current contact from the address book
  * The address book must provide a way to advance to the next contact or the previous contact.
  * the address book know if its empty or not
  * update current contact - given a field name, and a value the current contact either updates the given field if it already exists or adds it as a new field
  * get a count of how many contacts are in the address book
  * search for a contact or contacts that match some criteria (i.e. contains "David" in any of the fields)

## The UML

![address book UML](umlAddressBook.jpeg)

## Setup

1. Create a new Java Project in Eclipse.
The name of the project should follow our typical standard pipelineid-hw5.
Example: `adgowans-hw5`
1. Create a package called `edu.sbcc.hw5`
1. Download the following files and copy them into your newly created package.
  * [Contact.java](Contact.java)
  * [AddressBook.java](AddressBook.java)
  * [AddressBookTests.java](AddressBookTests.java)
1. Resolve any compile errors as in homework 3 by mousing over the first occurrence of `@Test` and adding JUnit to the build path.


## Assignment

Implement the address book application by filling in code in the methods and constructors provided.
Ensure all your tests pass.
Remember that you can run your tests by right clicking on the project | run as | Junit test.
The goal is to make the bar green. You can view the details about failed tests by clicking on one of the tests and viewing the Failure trace.
If you click on the failure trace it will take you to the code where the failure happened.
You can also use the debugger to step through your code and watch what is happening.

## Suggested Development Flow

1. Be sure to read all java docs in the code for tips.
1. Ensure all the "Contact Tests" pass first (commented in AddressBookTests.java).
  * implement setters and getters first, defining instance variables as needed
  * implement constructors next
  * implement toString method
1. Ensure all the "Address Book Tests" pass next.
  * implement constructor
  * implement get current contact
  * implement get contact count
  * implement is empty
  * implement add contact
  * implement next
  * implement previous
  * implement delete contact
  * implement update contact
  * implement search for contact

## Functional Requirements

1. AddressBook must use an ArrayList to hold its contacts
1. Contact must use a HashMap to hold its custom fields

## Grading

1. Points will be determined by passing tests, comments, and good programming practices.
