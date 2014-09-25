# Lecture 3 Notes

We continued our dicussion on classes and objects.

The emphasis was on:

1. classes
1. objects
1. instance variables
1. constructors
1. setters and getters
1. class varibales (static)
1. local variables


We discussed how instance variables belong to objects, class variables belong to classes, local variables belong to methods.

Example class with instance variable, class variable, a local variable, default constructor, and custom overloaded constructor.

```java
public class BankAccount {

  // class variable (has static) - belongs to the entire class
  private static Integer accountNumberPool = 0;

  // default constructor (no parameters)
  public BankAccount() {
    accountBalance = 0;
    accountNumber = accountNumberPool;
    accountNumberPool = accountNumberPool + 1;
  }

  // custom constructor with an initial balance parameter
  public BankAccount(Integer initialBalance) {
    accountBalance = initialBalance;
  }

  public void deposit(Integer amount) {
    // local variable - belongs to the method
    Integer newAccountBalance;
    newAccountBalance = accountBalance + amount;
    accountBalance = newAccountBalance;
  }

  // instance variables (no static) - belongs to an object
  private Double accountBalance;
  private Integer accountNumber;
}
```

## Quiz 2

You were given a reading quiz on Chapter 3. Here were some examples of where people had difficulty.

1. Which of the following statements is true about constructors?
  Select one:
  * a. The body of the constructor must initialize all instance variables or the constructor will not successfully compile. Incorrect
  * b. A constructor has a void return type.
  * c. You can only provide one constructor for a class.
  * d. Providing a constructor for a class is optional.

  The correct answer is d. Answer a. is wrong because a class will compile just fine without a constructor even defined.
  Additionally, it is not a compiler requirement to initialize variables in the constructor, just common practice.
  Answer b. is wrong because constructor's don't have a return type.
  Answer c. is wrong because you can overload the constructor with as many constructor's as you want, the difference between them is the paramater types and number that they accept.

1. What will be output from the following statements that use BankAccount class?
  ```java
  BankAccount first = new BankAccount (100);
  first.deposit (50.0);
  BankAccount second = new BankAccount (first.getBalance());
  first.deposit (50.0);
  BankAccount third = new BankAccount (first.getBalance());
  first.deposit (50.0);
  System.out.println (first.getBalance() + " "
  + second.getBalance() + " " + third.getBalance());
  ```
  * The first line instantiates a new instance of the BankAccount class named first and initializes the object to have an inital balance of 100.
  * The second line deposits 50 to the first object which now has a balance of 150.
  * The third line instantiates a new instance of the BankAccount class named second and initializes the object to have an initial balance of 150 (the balance of the first).
  * The fourth line deposits 50 to the first object which now has a balance of 200.
  * The fifth line instantiates a new instance of the BankAccount class named third and initializes the object to have an initial balance of 200 (the balance of the first).
  * The sixth line deposits 50 to the first object which now has a balance of 250.
  * The final line prints out the balance of the first object, the balance of the second object, and the balance of the third object.
  * first = 250, second = 150, third = 200
  * The print out is: 250 150 200

1. If a method has two parameters, one explicit and one implicit, and a return type of void, then the documentation comments should include:
  Select one:
  * a. One @param statement, and one @return statement
  * b. One @param statement, and no @return statement
  * c. Two @param statements, and one @return statement
  * d. Two @param statements, and no @return statement
  The correct answer b. The `@param` notation is used to document explicit parameters.
  The implicit parameter is automatically passed in and handled for you. It is a reference to the object on which the method is called and is passed in to a special variable called `this`.
  Answers a. and c. are wrong because the `@return` notation is excluded for method's with a void return type.
  Answer d. is wrong because it has two `@param`s.

1. Assuming the following code is the body of the main method, what output is generated?
  ```java
  BankAccount myAccount;
  System.out.println(myAccount.getBalance());
  ```
  Select one:
  * a. 1000.0
  * b. The code fragment has a syntax error and does not compile. Incorrect
  * c. 0.0
  * d. The code fragment does not compile because the local variable is not initialized.
  The correct answer is d. The local variable myAccount is not initialized. To initialize a reference variable we must either instantiate an object using new, or point it at an object that has already been instantiated.
