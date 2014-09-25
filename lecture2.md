# Lecture 2 Notes

We continued our discussion on classes and objects.

The emphasis was on:

1. classes
1. objects
1. instance variables
1. methods
1. setters and getters
1. tests

Example class with an instance variable(speed), with 3 methods.

```java
public class Car {

  // this is a getter method that return a car's current speed
  // getters don't take any parameters and return a value
  public Integer getSpeed() {
    return speed;
  }

  // this is a setter method that sets the current speed of a car
  // setters don't return a value, and accept as a parameter the speed
  // you want a car to have
  public void setSpeed(Integer speedToChangeTo) {
    speed = speedToChangeTo;
  }

  // this is a method (or behavior) of a car
  // it can accelerate the car by some amount provided as a parameter
  public void accelerate(Integer amountToIncreaseBy) {
    speed = speed + amountToIncreaseBy;
  }

	private Integer speed;
}
```

This is an example of a java application that uses the Car class and tests it.
```java
public class Main {

  public static void main(String[] args) {
    // instantiate an instance of the Car class by using the keyword new
    Car myEclipse = new Car();
    // this is an entirely different instance of a Car
    Car myBMW = new Car();

    // tests should always have an expected value that is hard coded
    // and an actual value that you are testing
    System.out.println("Testing myEclipse instance.")
    System.out.println("Expected value: 0 " + " Actual Value: " + myEclipse.getSpeed());
    myEclipse.accelerate(20);
    System.out.println("Expected value: 20" + " Actual Value: " + myEclipse.getSpeed());  
  }
}
```

## Quiz 1

You were given a quiz on Chapter 2. Here were some examples of where people had difficulty.
My biggest recommendation is that you can always type the code into eclipse and use the
debugger to step through the code to better understand what is happening.

1. What do object variables store? Variables hold values.
In the case of object variables they hold a value which is a reference to an object.

1. What is the output of the following code?
  ```java
  Circle c1 = new Circle(3);
  Circle c2 = c1;
  c1.setRadius(4);
  System.out.println(c2.getRadius());
  ```
  The first line instantiates a Circle object named c1 with a radius of 3.
  The second line creates a variable (not an object) and points at the same
  object as c1. That is to say that c1 and c2 refer to the same object (an instance of a Circle with radius 3).
  The third line calls the setRadius method on the c1 object and changes the radius of this object to 4.
  The final line prints our the value of the radius of the object that c2 refers to.
  Since c1 and c2 refer to the same object the answer is 4.

1. Which statement calls a constructor with no construction parameters?
  Select one:
  * a. Circle c = new Circle();
  * b. Circle c = new Circle;
  * c. Circle c = Circle()
  * d.

  A call to a constructor must have construction parameters.
	The correct answer is a. Answer b. is wrong because it doesn't end with ().
  A call to a constructor always has parentheses. Answer c. is wrong because the new command is not used.
  Answer d. is wrong because the default constructor does not take parameters.

1. Which of the following represents a method declaration with a void return type?
  Select one:
  * a. public void int getValue() { ... } Incorrect
  * b. public void setValue(int value) { ... }
  * c. void int getValue() { ... }
  * d. void public setValue(int value) { ... }

  The correct answer is b. Answer a. is wrong because it has return type void AND int. Methods can only have 1 return type.
  Answer c. is wrong because it has no access modifier(public,private,...) and has 2 return types.
  Answer d. is wrong because the access modifier comes first, before the return type.

1. What is the name of the type that denotes whole numbers?
  Select one:
  * a. integer Incorrect
  * b. double
  * c. int
  * d. whole

  The correct answer is int. Integer (capital I) would always be correct. Classes always start with an upper case letter.
  There is no such thing as integer (lower case i) in Java. int is a primitive and Integer is a reference type (class).
