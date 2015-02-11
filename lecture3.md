# Lecture 3 Notes

We continued our dicussion on classes and objects.

The emphasis was on:

1. classes
1. objects
1. instance variables
1. constructors
1. methods (accessors vs mutators)
1. setters and getters
1. class varibales (static)
1. local variables

## Class Basics

We discussed how to create a blue print of an object, called a `class`.

The fundamentals of a `class` include `attributes` and `behaviors`.

We discussed how to design a class using UML.

![Car UML](lecture3Uml.jpeg)

We discussed how to represent `private attributes` with a minus sign.

We discussed how to represent `public behaviors` with a plus sign.

Collectively all public aspects of a `class` make up the `Public Interface` of the class.

You will notices that `constructors`, `setters`, and `getters` are not represented in the UML class diagram.

We then walked through how to convert the UML into code.

```java
public class Car {

  private double fuelInTank = 10;
  private double sizeOfTank;

  public Car() {
    System.out.println("I am a constructor!");
  }

  public Car(double defaultFuelInTank) {
    this.fuelInTank = defaultFuelInTank;
  }

  public void accelerate() {
    System.out.println("I'm accelerating");
  }

  public void addFuel(double amountOfFuelToAdd) {
    fuelInTank = fuelInTank + amountOfFuelToAdd;
    System.out.println("I'm adding fuel");
  }

  public double getAmountOfFuelInTank() {
    return fuelInTank;
  }

  public void setAmountOfFuelInTank(double amountOfFuel) {
    this.fuelInTank = amountOfFuel;
  }

}
```

The above code show `private instance variables` `fuelInTank` and `sizeOfTank`.
It shows a `mutator` method `addFuel` because calling that method will change the state of the object it is called on.

We talked about "special" `setter` and `getter` methods.

`Setters` allow "users" of your classes to change the value of an instance variable while `getters` allow "users" to get the value of an instance variable.

The standard nomenclature is set{instance varaible} and get{instance variable}.

Examples: `setAmountOfFuelInTank` and `getAmountOfFuelInTank`.

Setters typically have a return type of `void` meaning they don't return anything and always take a parameter.

Getters typically don't have any parameters and always return something.

## Tests

To test our classes we always want to look at what the expected value of something is compared to the actual value of that something.

Below is an example of testing that our setter and getter work properly.

```java
public class CarTester {

  public static void main(String[] args) {

    new String();
    new String("David");

    Car myCar = new Car();
    myCar.setAmountOfFuelInTank(20);
    System.out.println("Expected Value = 20, Actual Value = "
        + myCar.getAmountOfFuelInTank());

    myCar.accelerate();

    String myName = new String("David");

    // Car yourCar = new Car();
    // yourCar.addFuel(5.0);
  }

}
```

We discussed how instance variables belong to objects, class variables belong to classes (only briefly mentioned), local variables belong to methods.

Example class with instance variable, class variable, a local variable, default constructor, and custom overloaded constructor.

```java
public class BankAccount {

  // class variable (has static) - belongs to the entire class
  private static int accountNumberPool = 0;

  // default constructor (no parameters)
  public BankAccount() {
    accountBalance = 0;
    accountNumber = accountNumberPool;
    accountNumberPool = accountNumberPool + 1;
  }

  // custom constructor with an initial balance parameter
  public BankAccount(int initialBalance) {
    accountBalance = initialBalance;
  }

  public void deposit(int amount) {
    // local variable - belongs to the method
    int newAccountBalance;
    newAccountBalance = accountBalance + amount;
    accountBalance = newAccountBalance;
  }

  // instance variables (no static) - belongs to an object
  private double accountBalance;
  private int accountNumber;
}
```

## `this` keyword

Finally, we briefly talked about the `this` keyword.

When a call a method on an object, the `this` keyword refers to a temporary local variable that is a reference to the object on which the method is called.

Example:

```java
public class Car {

  public void setSpeed(int speed) {
    this.speed = speed;
  }

  private int speed;
}
```

```java
Car myHonda = new Car();
myHonda.setSpeed(5);
```

In the two code snippets above the `myHonda` refers to an object of type `Car`. When I call the `setSpeed` method on the `myHonda` object a reference to the `myHonda` object is passed into the method automatically.

In the code in the class, the `this` will refer to whatever object the method is called on. Therefore `this.speed` refers to the instance variable speed and not the parameter speed which has local scope, that is only exists in the method.

## Lab 3 Solution

Most of you got the gist of lab 3. However there were some issues with constructor basics, and tests. Make sure you understand these concepts.

I expected your solution to look something like:

![lab 3 uml](lab3Uml.jpeg)

```java
public class Car {

  private double fuel;
  private double efficiency; // in miles/gallon

  public Car(double efficiency) {
    this.efficiency = efficiency;
    fuel = 0;
  }

  public double getFuel() {
    return fuel;
  }

  public void drive(double distance) {
    fuel -= distance / efficiency;
  }

  public void addFuel(double amountToAdd) {
    fuel += amountToAdd;
  }

}
```

```java
public class CarTester {

  public static void main(String[] args) {

    Car myEclipse = new Car(30); // create a car that gets 30 miles to the
                    // gallon
    myEclipse.addFuel(14); // fill up the 14 gallon tank
    myEclipse.drive(3); // drive 10 miles
    System.out
        .println("Expected fuel left in tank: 13.9 gallons, Actual fuel left in tank: "
            + myEclipse.getFuel() + " gallons.");

    myEclipse.drive(9);
    System.out
        .println("Expected fuel left in tank: 13.6 gallons, Actual fuel left in tank: "
            + myEclipse.getFuel() + " gallons.");

    myEclipse.drive(18);
    System.out
        .println("Expected fuel left in tank: 13.0 gallons, Actual fuel left in tank: "
            + myEclipse.getFuel() + " gallons.");
  }

}
```

## Lecture Slides

![slide1](cs120lecture3.001.png)
![slide2](cs120lecture3.002.png)
![slide3](cs120lecture3.003.png)
![slide4](cs120lecture3.004.png)
![slide5](cs120lecture3.005.png)
