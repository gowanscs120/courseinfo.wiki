# Homework 4 - Designing a full Application with UML (10 Points)

## Objectives

To get practice with using UML Class diagrams to design a solution to a problem.

Key Concepts:

* Class Diagram
* attributes
* behaviors
* dependency relationship (depends on)

## The Problem

We want to build an Address Book application to manage our contacts (think Outlook or Gmail).

* Our Address Book application will consist of an Address Book, Contacts, and a command line Menu System.
* Each Contact can have a first name, last name, phone number, email address, and any number of custom fields.
* The Address Book will support the following features:
  * add a contact
  * delete a contact
  * update a contact
  * search for a contact or contacts that match some criteria (i.e. has first name "David")
  * get a count of how many contacts are in the address book
* Our Menu System should provide a console based user interface for a User to navigate our application and support all the features of an AddressBook (input and output of the menus only; the Menu System will not be referencing an address book directly).
* Finally our Main application will handle all the calls to the menu system and address book.

## Assignment

1. Create a UML Class Diagram that meets the requirements of the problem above.
Use [Genmymodel](http://www.genmymodel.com/) to create the diagram. See the UML tutorial for this week. **BE EXPLICIT!**
  * Each attribute should have a type
  * Each behavior should have a return type and any necessary parameters defined.
  * Multiplicity should be defined
  * Make sure arrows point in the right direction (only using "depends on" relationship).
1. Create a screen shot of your diagram and save as PNG or JPEG.
1. Upload your screen shot for this assignment. (No eclipse project, no code, just the screen shot of your UML Class Diagram)

## Grading  

1. Excellent - All of the requirements that are stated above are expressed in the design somehow (e.g. there is a Contact class). Proper relationships are shown (depends on only at this point, arrows point in right direction).
1. Satisfactory - Nearly all of the requirements that are explicitly stated above are expressed in the design somehow. Relationships between classes are substantially correct.
1. Unsatisfactory - Requirements described are not expressed in the design. Invalid or poor inter-class relationships.
