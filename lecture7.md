# Lecture 7 Notes - Midterm Review

The midterm exam will be composed of 20 multiple choice questions and 4 questions that will require coding.

The multiple choice questions will be similar to the quiz questions with emphasis on analyzing code.

The coding questions will emphasize String manipulation, ArrayLists, HashMaps, Classes, and Objects.

The last coding question will include UML (layer cakes), and coding up classes with attributes and behaviors, and using instances of your classes.

Recommendations:

* Make sure you have completed and understand the homework assignments.
* Make sure you review the in-class assignments.
* Make sure you review your quizes.
* Make sure you review the lecture notes.

Content will be inclusive of all content up to and including for loops, and the Address Book Application, even though the due date has been extended.

Topics covered:

* classes
* objects
* instance variables
* class variables
* local variables
* instance methods
* class methods
* input, output - Scanner, System.out
* strings
* array lists
* decisions - if, if ... else, switch
* while loops
* for loops
* hash maps

There is no quiz due for the week of the midterm, (before the midterm at 3). Use the extra time to study.

## Example multiple choice questions:

1. What is the output of the following code:

  ```java
  Circle c1 = new Circle(3);
  Circle c2 = c1;
  c1.setRadius(4);
  System.out.println(c2.getRadius());
  ```

1. What will be output from the following statements that use BankAccount class?

  ```java
  BankAccount first = new BankAccount (100);
  first.deposit (50.0);
  BankAccount second = new BankAccount (first.getBalance());
  first.deposit (50.0);
  BankAccount third = new BankAccount (first.getBalance());
  first.deposit (50.0);
  System.out.println (first.getBalance() + " "
  + second.getBalance() + third.getBalance());
  ```

1. Assuming that the user inputs a value of 25000 for the pay and 10 for the bonus rate in the following code snippet, what is the output?

  ```java
  public static void main(String[] args)
  {
     Scanner in = new Scanner(System.in);
     System.out.print("Enter the pay: ");
     double pay = in.nextDouble();
     System.out.print("Enter the bonus rate: ");
     double bonus = in.nextDouble();

     System.out.println("The new pay is " +
        (pay + pay * (bonus / 100.0)));
  }
  ```

1. What is the output of the code snippet below?

  ```java
  ArrayList<String> names = new ArrayList<String>();
  names.add("John");
  names.add("Jerry");
  ArrayList<String> friends = new ArrayList<String>(names);
  friends.add("Harry");
  System.out.println("Friends: " + freinds);
  System.out.println("Names: " + names);
  ```

1. What is the output of the following code snippet?

  ```java
  double income = 45000;
  double cutoff = 55000;
  double minIncome = 30000;
  if (minIncome > income)
  {
     System.out.println("Minimum income requirement is not met.");
  }
  if (cutoff < income)
  {
   System.out.println("Maximum income limit is exceeded.");
  }
  else
  {
     System.out.println("Income requirement is met.");
  }
  ```

1. What is the output of the code snippet given below?

  ```java
  int i = 0;
  while (i != 9)
  {
     System.out.println("" + i);
     i = i + 2;
  }
  ```

1. What values does counter variable i assume when this loop executes?

  ```java
  for (int i = 20; i >= 2; i = i - 6)
  {
     System.out.print(i + ",");
  }
  ```


## Example coding questions:
