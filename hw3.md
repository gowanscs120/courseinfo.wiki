# Homework 3 - More practice with Classes and Objects (10 points)

## Objective

To give you more practice with building Classes and instantiating instances of those classes (objects).

Key Concepts:

* Constructors
* instance variables
* setters and getters
* using instances of your classes
* nouns and verbs list
* uml class diagram
* calling methods on an object

## The Problem

We want to build a library software system.

The first step in building our software product is to model a book and trilogy.

* A book has an author, a publisher, and a title.
* A trilogy has a name and is comprised of three books: book1, book2, and book3.

## The Setup

1. Create a Java project in eclipse named {first initial}{middle initial}{lastname}-hw3.
1. Create a new package in the project named `edu.sbcc.hw3`.
1. Create a new class named `Book` inside your newly created package. **It must start with an upper case letter**. You will notice that the `.java` file that is created for you matches the name of the class. This is required by Java or the project won't build.
1. Create a new class named `Trilogy` inside your newly created package.
1. Download (Right click and select "Save link as ...") [this java file](Hw3Tester.java) and drag the file into your package.
1. Double click on the file in eclipse to open it. You will see a bunch of red lines (errors).
1. Mouse over the first `@Test`. A little pop up box will provide you with recommended solutions.
1. Click on the Add Junit 4 library to the build path option. **IMPORTANT**
1. You will still see errors in this code until you implement both Book and Trilogy classes.

## Assignment

1. First create a list of nouns and verbs from the bulleted points in the Problem section.
1. Drag and drop your list into your eclipse project.
1. Next implement your Book class.
  * add instance variables from your noun list that are appropriate for a Book. (Hint: there are 3)
  * implement both a setter and a getter for each instance variable.
    * a setter should follow the book's naming convention set{VariableName}. Example: `setAuthor`.
    * a getter should follow the book's naming convention get{VariableName}. Example: `getAuthor`.
  * implement a constructor that takes as arguments title, author, and publisher (in that order).
1. You can now start running tests. To run the tests right click on the Hw3Tester.java file -> run as... Junit Test. You may get a box saying you have errors. Ignore it and click "Proceed".
1. You will see some tests passed (green) and some tests failed (red) because we have not yet implemented our Trilogy class.
1. Next implement your Trilogy class.
  * add instance variables from your noun list that are appropriate for a Trilogy. (Hint: there are 4).
  * implement both a setter and a getter for each instance variable.
    * a setter should follow the book's naming convention set{VariableName}. Example: `setBook1`.
    * a getter should follow the book's naming convention get{VariableName}. Example: `getBook1`.
1. You can again run your tests as above. If everything was implemented correctly all tests pass you should see a green bar.
1. If all tests did not pass you can click on the failing test and it give you information on why it failed.
1. You can look at the test code for the test and see what the expected values are and what the tests are doing.

## Grading

I have included 8 unit tests. Each test is worth 1 point. When you run the tests it will evaluate and inform you of your **estimated** score.

**Do not try to cheat the tests. I will be running the same tests with different values for purposes of grading.**

I have 2 additional points that will be graded manually.

* (1 point) Your code is documented (comments/javadocs).
* (1 point) Nouns and verbs list which should be included in your submitted eclipse project.

## Possible problems
1. Didn't follow naming conventions for setters and getters: look at the tests and see what the expected name of your methods should be
1. Junit not included for tests: right click project -> configure build path; select Libraries tab, click on Add Library..., double click on Junit, click finish.
