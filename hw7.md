# Homework 7 (40 points)

Your task for this homework assignment is to create a simple banking system.
This banking system will support the following:

1. a basic console based interface for interacting with the banking system
1. 2 different types of accounts: checking, savings
1. Unique account numbers for each account
1. deposits, withdrawals
1. penalty fees
1. sorting accounts based on current balance
1. loading account information from a file

## UML

![uml](hw7uml.png)

## Functional Requirements

* All deposits should be validated, i.e. a negative amount can not be provided to deposit.
* All withdrawals should be validated, i.e. a negative amount can not be provided to withdraw
* deposit and withdrawal methods should throw an Exception when they don't pass validation
* over drawing any account is allowed but a fee is subtracted from the balance, regardless if the balance is already negative
* if an account already has a negative balance another withdrawal can't be made
* savings accounts accrue interest whenever the calculateInterest method is called: `amount = balance * interestRate/365`. This amount is then added to the balance.
* whenever a withdrawal is made from a checking account a fee is subtracted from the balance.
* all thrown exceptions should be handled
* deposit and withdraw methods return some string that explains the results of the method call
* Your accounts in your BankingSystem implementation should be stored in a List and should be declared with an interface: `private List<Account> accounts;`
* You can add any other public interface elements you want, but at a minimum the above UML should be completely implemented
* You can use `Collections.sort(Comparable)` to sort your list which should be used when you display the accounts
* All classes and public methods must be documented with javadocs.
* All implementations must use meaningful variable names.
* Complex implementation details should be commented.
* deposit and withdraw methods return a string which should be a message that includes the results of the deposit or withdraw call.

## Setup

1. Create a new java project with our usual setup: `adgowans-hw7`.
1. Create a package: `edu.sbcc.hw7`.
1. Create a class called Account.
1. Create a class called Savings.
1. Create a class called Checking.
1. Create a class called BankingSystem.
1. Create a class called Main.
1. Implement all classes based on UML diagram and also generate getters and setters for all instance variables.
1. Download the following file to your package: [Hw7Tests.java](Hw7Tests.java)
1. Fill in the provided tests by writing your own junit tests.
1. Download the following sample input file to the root level of your project (top level folder of your eclipse project, not the package or src folder): [accounts.txt](accounts.txt) - the first number is the type (checking or savings) of an account, the second string is the name on the account, the next number is the initial balance, the fourth field is the fee for a checking account or the interest for a savings account.

## Turnin

1. Zip up your entire eclipse project and submit it.

## Grading Breakdown

1. 10 points on your Account implementation.
1. 10 points on your Savings implementation.
1. 5 points on your Checking implementation.
1. 5 points on your BankingSystem implementation.
1. 5 points on your Main class implementation.
1. 5 points on your Hw7Tests class implementation.
