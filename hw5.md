# Homework 5 - Implementing the Address Book (20 points)

## Objectives

* More practice with classes and objects and using them together to solve a problem
* Practice with decisions in Java
* Practice with loops in Java
* Practice with Lists in Java
* Introduction to Hash Maps

## The problem

We want to build an Address Book application to manage our contacts (think Outlook or Gmail).

* Our Address Book application will consist of an Address Book, Contacts, and a command line Menu System.
* Each Contact can have a first name, last name, phone number, email address, and any number of custom fields.
* The Address Book will support the following features:
  * add a contact
  * delete a contact
  * update a contact
  * search for a contact or contacts that match some criteria (i.e. contains "David")
  * get a count of how many contacts are in the address book
* Our Menu System should provide a console based user interface for a User to navigate our application and support all the features of an AddressBook (input and output of the menus only; the Menu System will not be referencing an address book directly).
* The Main application will handle all the calls to the menu system and address book.
* The address book will always have a knowledge of the current contact. (We do not want to display all contacts at once, or it would look a bit messy on the console).
* The address book must provide a way to advance to the next contact or the previous contact.
* The Main application should always display the current contact after displaying a menu.

## The UML

I took everyone's UML who got it in on Wednesday and made a formal UML diagram for the assignment.

![address book UML](umlAddressBook.png)

## Setup

1. Create a new Java Project in Eclipse.
The name of the project should follow our typical standard {First Initial}{Middle Initial}{Last Name}-hw5.
Example: `adgowans-hw5`
1. Create a package called `edu.sbcc.hw5`
1. Download the following files and copy them into your newly created package.
  * [Contact.java](Contact.java)
  * [AddressBook.java](AddressBook.java)
  * [MenuSystem.java](MenuSystem.java)
  * [Main.java](Main.java)
  * [Week1Tests.java](Week1Tests.java)
  * [Week2Tests.java](Week2Tests.java)
1. Resolve any compile errors as in homework 3 by mousing over the first occurrence of `@Test` and adding JUnit to the build path.


## Assignment

Implement the address book application by filling in code in the methods and constructors provided.
Ensure all your tests pass. I will provide you with two sets of test. The first set will be provided for you on 9/25.
The second set of tests will be provided for you the week after. Your final grade will be determined by the second set of tests.
Remember that you can run your tests by right clicking on the project | run as | Junit test.
The goal is to make the bar green. You can view the details about failed tests by clicking on one of the tests and viewing the Failure trace.
If you click on the failure trace it will take you to the code where the failure happened.
You can also use the debugger to step through your code and watch what is happening.

## Suggested Development Flow

1. Be sure to read all java docs in the code for tips.
1. Ensure all the "Contact Tests" pass first. (Don't worry about custom fields the first week).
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
1. Implement your "main".
  * should continue to run until user quits the application (think while loop)
  * menu item selection can be done with scanner
  * selection handling can be done with if/else and/or switch statements

## Grading

1. Grades will be determined by the second set of tests
1. One point will be earned for each test that passes (15 tests total)
1. 5 points will be manually graded based on your main application implementation, comments through out all your classes, and variable names.

## Example Interactions

Adding Contacts:

![adding contacts](addingContacts.png)

Navigation Contacts with prev and next:

![navigating contacts](prevNextContact.png)
