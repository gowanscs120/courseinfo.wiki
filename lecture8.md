# Lecture 8 Notes

We went over the midterm. The midterm questions and answers with explanations follow.
This will make a good study guide for the final.

## Question 1

What is the output of the following code snippet:

```java
String outputString = new String();
for (int i = -1; i <= 9; i += 2) {
	outputString = outputString + i + ",";
}
System.out.println(outputString);
```

a) -1,1,3,5,7,9,

b) -1,1,3,5,7,9

c) -1,1,3,5,7

d) -1,1,3,5,7,

e) -1,1,3,5,7,9,11

** The correct answer is a. **

1. The loop starts at `i = -1`.
1. The evaluation: Is `-1 <= 9`? YES, execute the block -> outputString = "-1,"
1. Increment `i` by 2 -> `i = 1`.
1. The evaluation: Is `1 <= 9`? YES, execute the block -> outputString = "-1,1,"
1. We cannot cancel out any of the answers at this point.
1. Increment `i` by 2 -> `i = 3`.
1. The evaluation: Is `3 <= 9`? YES, execute the block -> outputString = "-1,1,3,"
1. We cannot cancel out any of the answers at this point.
1. Increment `i` by 2 -> `i = 5`.
1. The evaluation: Is `5 <= 9`? YES, execute the block -> outputString = "-1,1,3,5,"
1. We cannot cancel out any of the answers at this point.
1. Increment `i` by 2 -> `i = 7`.
1. The evaluation: Is `7 <= 9`? YES, execute the block -> outputString = "-1,1,3,5,7,"
1. We cannot cancel out any of the answers at this point.
1. Increment `i` by 2 -> `i = 9`.
1. The evaluation: Is `9 <= 9`? YES, execute the block -> outputString = "-1,1,3,5,7,9,"
1. We can cancel out c and d at this point, leaving you a 33% chance of a, b, or e.
1. Increment `i` by 2 -> `i = 11`.
1. The evaluation: Is `11 <= 9`? NO, fall out of the loop and execute next line of code.
1. The output is thus "-1,1,3,5,7,9," and the correct answer is "a".

## Question 2

```java
public class Circle {
	public Circle(double radius) {
		this.radius = radius;
	}
	public double calculateArea() {
		double radius = 3.0;
		return 3.14 * radius * radius;
	}
	private double radius;
}
```

What is the output of the following code snippet:

```java
Circle circle = new Circle(5.0);
System.out.println(circle.calculateArea());
```

a) 12.56

b) 3.14

c) 78.5

d) 6.28

e) None of the above.

** The correct answer is e. **

1. The main point of this question is to understand instance variables and local variables.
1. First we instantiate an instance of Circle passing `5.0` to its constructor.
1. This sets the circle object's instance variable `radius` to `5.0`.
1. Next we call the calculateArea method on the circle object.
1. The calculateArea method creates a local variable `radius` and sets it to `2.0`.
1. The method then returns `3.14 * radius * radius`. The local variable radius has precedence therefore the result of `3.14 * 3.0 * 3.0 = 28.26` is returned.
1. Finally we print out the return value. The answer is thus e.

## Question 3

What is the output of the following code snippet:

```java
String monthsString = "January,February,March";
String[] months = monthsString.split(",");
monthsString = "";
for (String month : months) {
	monthsString += month.substring(1, 3) + ",";
}
System.out.println(monthsString);
```

a) Jan,Feb,Mar,

b) Jan,Feb,Mar

c) January,February,March

d) an,eb,ar,

e) None of the above.

** The correct answer is d. **

1. The main point of this question is to test your basic string parsing knowledge.
1. First we create a String object "January, February, March" and assign it to the variable `monthsString`.
1. Next we call `split` on the `monthsString` object with a comma.
1. This returns an array that looks like: `[January, February, March]`.
1. The returned array is assigned to the `months` variable.
1. We then create an empty string object and assign it to the `monthsString` object.
1. For each month in the months array we append a substring of that month to the `monthsString`.
1. The first iteration `month` takes on the value "January".
1. We call `substring(1,3)` on the `month` object.
1. Since strings are zero indexed, and substring's start index is inclusive while it's end index is exclusive we get: "an".
1. We add a comma to the end giving us: "an,".
1. We then add this to whatever is previously in `monthsString` and reassign the result to `monthsString` giving us `monthsString = "an,"`.
1. The next iteration `month` takes on the value "February".
1. We call `substring(1,3)` on the `month` object giving us: "eb".
1. We add a comma to the end giving us: "eb,".
1. We then add this to whatever is previously in `monthsString` and reassign the result to `monthsString` giving us `monthsString = "an,eb,"`.
1. The final iteration `month` takes on the value "March".
1. We call `substring(1,3)` on the `month` object giving us: "ar".
1. We add a comma to the end giving us: "ar,".
1. We then add this to whatever is previously in `monthsString` and reassign the result to `monthsString` giving us `monthsString = "an,eb,ar,"`.
1. We fall out of the loop and print out `monthsString` giving us answer d.

## Question 4

What is the output of the following code snippet:

```java
int counter = 14;
while (counter >= 6) {
	System.out.print(counter);
	counter = counter - 3;
}
```

a) 131197

b) 1412108

c) 141186

d) 14118

e) None of the above.

** The correct answer is d. **

1. The main point of this question was to check your basic knowledge of while loops in java.
1. We initialize the `count = 14`.
1. We evaluate the while condition: Is `14 >= 6`? YES, so we execute the block.
1. We print out `14` without a new line character.
1. We decrement our counter by 3: `counter = 11`.
1. We evaluate the while condition: Is `11 >= 6`? YES, so we execute the block.
1. We print out `11` without a new line character. Our console now looks like: "1411" and we can cancel out choices a and b, leaving c,d, or f.
1. We decrement our count by 3: `counter = 8`.
1. We evaluate the while condition: Is `8 >= 6`? YES, so we execute the block.
1. We print out `8` without a new line character. Our console now looks like: "14118". We can't cancel out any more choices at this point.
1. We decrement our count by 3: `counter = 5`.
1. We evaluate the while condition: Is `5 >- 6`? NO, se we fall out of the loop and the final answer is d.

## Question 5

What is the output of the following code snippet:

```java
for (int i = 28; i > 19; i -= 2) {
	System.out.print(i);
}
```

a) 282624

b) 28262422

c) 2826

d) 282623

e) None of the above.

** The correct answer is e. **

1. The main point of this question was to check your basic knowledge of a for loop in java.
1. We initialize `i = 28`.
1. We evaluate the loop condition: Is `28 > 19`? YES, so we execute the block.
1. We print out 28 without the newline character.
1. We decrement i by 2: `i = 26`.
1. We evaluate the loop condition: Is `26 > 19`? YES, so we execute the block.
1. We print out 26 without the newline character. Our output console now looks like: "2826". We can't cancel out any answers.
1. We decrement i by 2: `i = 24`.
1. We evaluate the loop condition: Is `24 > 19`? YES, so we execute the block.
1. We print out 24 without the newline character. Our output console now looks like: "282624". We can cancel out answer c, leaving a, b, d, or e.
1. We decrement i by 2: `i = 22`.
1. We evaluate the loop condition: Is `22 > 19`? YES, so we execute the block.
1. We print out 22 without the newline character. Our output console now looks like: "28262422". We can cancel out a and d, leaving b or e.
1. We decrement i by 2: `i = 20`.
1. We evaluate the loop condition: Is `20 > 19`? YES, so we execute the block.
1. We print out 20 without the newline character. Our output console now looks like: "2826242220". We can cancel out b, leaving only e as the answer.

## Question 6

What is the output of the following code snippet:

```java
HashMap<String, Integer> ngramFrequencies = new HashMap<String, Integer>();
ngramFrequencies.put("cat", 3);
ngramFrequencies.put("ape", 4);
ngramFrequencies.put("dog", 1);
ngramFrequencies.put("bat", 5);
System.out.println(“Frequency: ” + ngramFrequencies.get("bat"));
```

a) Frequency: 1

b) Frequency: 2

c) Frequency: 3

d) Frequency: 4

e) None of the above.

** The correct answer is e. **

1. The main point of this question is to see if you understand the fundamentals of accessing a `HashMap` in java.
1. First we instantiate an instance of `HashMap` that has a `String` as a key, and an `Integer` as a value.
1. We assign the object to `ngramFrequencies`.
1. We put the **key** "cat" into the `HashMap` with the **value** 3.
1. We put the **key** "ape" into the `HashMap` with the **value** 4.
1. We put the **key** "dog" into the `HashMap` with the **value** 1.
1. We put the **key** "bat" into the `HashMap` with the **value** 5.
1. We next get the **value** associated with the **key** "bat" which would be 5.
1. We then add that to the `String` "Frequency: ", giving us the `String` "Frequency: 5".
1. We print out "Frequency: 5" to the console. There is no option, so e must be the correct answer.

## Question 7

Given the following definition of class Car:

```java
public class Car {
	public Car(int fuel) {
		this.fuel = fuel;
	}

	public void accelerate(int amount) {
		if (fuel - amount > 0) {
			fuel -= amount;
		}
	}

	public int getFuel() {
		return fuel;
	}

	public String toString() {
		return "Fuel left: " + fuel;
	}

	private int fuel;
}
```

What is the output of the following code snippet:
```java
ArrayList<Car> cars = new ArrayList<Car>();
cars.add(new Car(10));
cars.add(new Car(1000));
cars.add(new Car(100));
int amount = 5;
for (Car car : cars) {
	car.accelerate(amount);
	amount *= 5;
}
System.out.println(cars);
```

a) [Fuel left: 5, Fuel left: 75, Fuel left: 875]

b) [Fuel left: 5, Fuel left: 975, Fuel left: 100]

c) [Fuel left: 995, Fuel left: 10, Fuel left: 100]

d) [Fuel left: 95, Fuel left: 975, Fuel left: 10]

e) None of the above.

** The correct answer is b. **

1. The point of this question is to test your knowledge of using objects in an `ArrayList`.
1. First we instantiate an instance of `ArrayList` of `Car`s.
1. We assign this object to the variable `cars`.
1. We add a new instance of `Car` passing `10` to its constructor which sets its instance variable fuel to `10`.
1. We add a new instance of `Car` passing `1000` to its constructor which sets its instance variable fuel to `1000`.
1. We add a new instance of `Car` passing `100` to its constructor which sets its instance variable fuel to `100`.
1. We create a new variable `amount` and assign the value `5` to it.
1. For each `Car` instance in `cars` we call the `accelerate` method on that `Car` instance.
1. The first iteration we are calling `accelerate` on the `Car` instance (first in the list) with `fuel = 10` and passing the method the value `5`.
1. We evaluate the `if` statement which asks if the `10 - 5 > 0` then subtract `5` from the fuel. Therefore, `fuel = 5` for the first car.
1. Next we multiply `amount * 5 = 5 * 5 = 25` and assign the result back to `amount`, giving us `amount = 25`.
1. The second iteration we are calling `accelerate` on the `Car` instance (second in the list) with `fuel = 1000` and passing the method the value `25`.
1. We evaluate the `if` statement which asks if the `1000 - 25 > 0` then subtract `25` from the fuel. Therefore, `fuel = 975` for the second car.
1. Next we multiply `amount * 5 = 25 * 5 = 125` and assign the result back to `amount`, giving us `amount = 125`.
1. The final iteration we are calling `accelerate` on the `Car` instance (third in the list) with `fuel = 100` and passing the method the value `125`.
1. We evaluate the `if` statement which asks if the `100 - 125 > 0` then subtract `25` from the fuel. Therefore, `fuel = 100` because the `if` condition evaluates to false.
1. Next we multiply `amount * 5 = 125 * 5 = 625` and assign the result back to `amount`, giving us `amount = 625`.
1. We fall out of the loop and print the list of cars to the console: "[Fuel left: 5, Fuel left: 975, Fuel left: 100]" which is answer b.


## Question 8

Given the following definition of class Contact:

```java
public class Contact {
	public Contact(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	private String firstName;
	private String lastName;
}
```

What is the output of the following code snippet:

```java
ArrayList<Contact> famousComputerScientists = new ArrayList<Contact>();
famousComputerScientists.add(new Contact("Richard", "Helm"));
famousComputerScientists.add(new Contact("Donald", "Knuth"));
for (Contact contact : famousComputerScientists) {
	System.out.print(contact.getLastName() + ", "
		+ contact.getFirstName() + ";");
}
```

a) Donald, Knuth;Richard, Helm;

b) Richard, Helm;Donald, Knuth;

c) Helm, Richard;Knuth, Donald;

d) Knuth, Donald;Helm, Richard;

e) None of the above.

** The correct answer is c. **

1. The point of this question is to test your knowledge of using objects in an `ArrayList`.
1. First we instantiate an instance of `ArrayList` of `Contact`s.
1. We assign this object to the variable `famousComputerScientists`.
1. We add a new instance of `Contact` passing "Richard" and "Helm" to its constructor which sets its instance variable `firstName` to "Richard" and `lastName` to "Helm".
1. We add a new instance of `Contact` passing "Donald" and "Knuth" to its constructor which sets its instance variable `firstName` to "Donald" and `lastName` to "Knuth".
1. For each instance of `Contact` in the list of `Contact`s we do a printout.
1. The first iteration we get the `lastName` add a ", " and get the `firstName` and add a ";" giving us: "Helm, Richard;" which we print out to the console without a newline character. This cancels out answer a, b, d leaving c and e.
1. The second iteration we get the `lastName` add a ", " and get the `firstName` and add a ";" giving us: "Knuth, Donald;" which we print out to the console without a new line character.
1. Our console now looks like: "Helm, Richard;Knuth, Donald;" which is answer c.

## Question 9

Given the definition of class Contact from problem 8 what is the output of the following code snippet:

```java
Contact yetAnotherContact = new Contact("Bruce", "Lee");
System.out.print("First Name: " + Contact.getFirstName());
System.out.print(", Last Name: " + yetAnotherContact.getLastName());
```

a) First Name: Lee, Last Name: Bruce

b) First Name: Bruce, Last Name: Lee

c) First Name: Donald, Last Name: Knuth

d) First Name: Knuth, Last Name: Donald

e) None of the above.

** The correct answer is e. **

1. The point of this question was to check your understanding of calling methods on instance objects.
1. First we instantiate an instance of `Contact` passing "Bruce" and "Lee" to its constructor. This sets the instance variables `firstName` to "Bruce" and `lastName` to "Lee".
1. We assign this object to the variable `yetAnotherContact`.
1. We then call the `getFirstName` method on the `Contact` class which would cause a compile error. ** We must call the instance method on an instance object, in this case `yetAnotherContact`. Therefore the correct answer is e, None of the above.

## Question 10

Given the following definition of class BankAccount:

```java
public class BankAccount {
	public BankAccount(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		balance += amount;
	}
	public double getBalance() {
		return balance;
	}
	private double balance;
}
```

What is the output of the following code snippet:

```java
BankAccount savings = new BankAccount(100.00);
savings.deposit(25.00);
BankAccount checking = new BankAccount(savings.getBalance());
savings.deposit(75.00);
BankAccount moneyMarket = new BankAccount(savings.getBalance());
moneyMarket.deposit(225.00);
BankAccount retirement = new BankAccount(checking.getBalance());
retirement.deposit(50.00);
System.out.println("Current Balance: " + retirement.getBalance());
```

a) Current Balance: 125.0

b) Current Balance: 425.0

c) Current Balance: 200.0

d) Current Balance: 175.0

e) None of the above.

** The correct answer is d. **

1. This was intended to be a gimmie for those of you who studied the sample midterm. This was straight from the sample midterm, and was intended to test your ability to follow the logic instantiating instance objects and calling methods on those objects.
1. First we instantiated an instance of `BankAccount` with a balance of 100 and assigned the object to `savings`.
1. We deposited `25.00` to `savings`, thus the `savings` object has a balance of `125.00`.
1. We next created an instance object called `checking` with a balance of `125.00`.
1. We deposited `75.00` to `savings`, thus the `savings` object has a balance of `200.00`.
1. We next created an instance object called `moneyMarket` with a balance of `200.00`.
1. We deposited `225.00` to `moneyMarket`, thus the `moneyMarket` object has a balance of `425.00`.
1. We next created an instance object called `retirement` with a balance of `125.00`.
1. We deposited `50.00` to `retirement`, thus the `retirement` object has a balance of `175.00`.
1. Finally we printed out the balance of `retirement` which is `175.00`, answer d.

## Question 11

Given the following definition of class Rectangle:

```java
public class Rectangle {

	public Rectangle(int width) {
		this.width = width;
	}

	public int calculateArea() {
		return width * width;
	}

	private int width = 2;
}
```

What is the output of the following code snippet:

```java
Rectangle smallRectangle = new Rectangle();
Rectangle largeRectangle = new Rectangle(100);
int area = smallRectangle.calculateArea() + largeRectangle.calculateArea();
System.out.println(area);
```

a) 10004

b) 1004

c) 104

d) 10000

e) None of the above.

** The correct answer is e. **

1. The point of this question was to check your understanding of constructors, specifically the **default** constructor. If we create a class with no constructor defined, Java automatically generates a **defalut** no argument constructor for us. As soon as we define our own constructor in a class, this is no longer the case.
1. Therefore since class `Rectangle` has a custom constructor defined, there is no constructor with no arguments.
1. Finally, we are unable to do: `new Rectangle()` and the code will not compile, giving us answer e, None of the above.

## Question 12

(15 points) An armstrong number is a number which equals the sum of each individual digit raised to the number of digits power. For example, 371 is an armstrong number because 3 * 3 * 3 + 7 * 7 * 7 + 1 * 1 * 1 = 371. Write a **method** that returns true if the given number (as a parameter) is an armstrong number, false otherwise. This method should be written for any arbitrary number.

Answer:

I was looking for your ability to create a method and do some logic with loops and `if` statements.

```java
// 5 points - method structure
public boolean isArmstrongNumber(int number) {
	String numberAsString = Integer.toString(number);
	int power = numberAsString.length();

	// 5 points - algorithm, loop through each digit summing the powers
	int sum = 0;
	for (int i = 0; i < numberAsString.length(); i++) {
		// extract digit
		String digitAsString = Character.toString(numberAsString.charAt(i));
		int digit = Integer.parseInt(digitAsString);

		// calculate power and add to running sum
		sum += Math.pow(digit, power);
	}

	// 5 points - if..else with return statements or equivalent
	if (sum == number) {
		return true;
	} else {
		return false;
	}
}
```

## Question 13

(30 points) Given the following UML Class Diagram:

Implement these two classes.

This is a model of a freeway simulator. Each car knows its current x and y position on the freeway system.

The drive method should increase/decrease the x/y coordinate based on the amount provided as a parameter and the direction of the car (North, South, East, West) which does not change.

When traveling East the drive method should increase the x position.
When traveling North the drive method should increase the y position.

The Car class should have setters and getters for each instance variable.

The Car class should have a constructor that takes an initial x, y, and direction.

The FreewaySimulator class should have a constructor that takes the number of cars to simulate as an argument. The constructor puts the given number of cars on the freeway system. Each car should start with a random x and y between 0 and 100. Each car should start with a random direction.

The runSimulator method should run a simulation of cars driving on the freeway system for the number of iterations provided as an argument.

Each iteration should call the drive method of each car object on the freeway system. The argument passed to the drive method should be a random number between 1 and 5.

Answer:

I was looking at your ability to create a class with setters, getters, methods, instance variables. I was also testing your ability to do loops and decisions using a list. Point assignments are in the comments. I did give partial credit.

```java
// 5 points class declaration, instance variable, constructor
public class Freeway {

	private ArrayList<Car> cars;

	public Freeway(int numberOfCars) {
		cars = new ArrayList<Car>();
		for (int i = 0; i < numberOfCars; i++) {
			int num = (int) (Math.random() * 4);
			String direction = null;
			switch (num) {
			case 0:
				direction = "E";
				break;
			case 1:
				direction = "S";
				break;
			case 2:
				direction = "W";
				break;
			default:
				direction = "N";
				break;
			}
			cars.add(new Car((int) (Math.random() * 100),
					(int) (Math.random() * 100), direction));
		}
	}

	// 5 points method and iteration over the list of cars
	public void runSimulation(int iterations) {
		for (int i = 0; i < iterations; i++) {
			for (Car car : cars) {
				car.drive((int) (Math.random() * 4 + 1));
			}
			System.out.println(cars);
		}
	}
}
```

```java
// 5 points class declaration with instance variables
public class Car {

	private int x;
	private int y;
	private String direction;

	// 5 points constructor
	public Car(int x, int y, String direction) {
		super();
		this.x = x;
		this.y = y;
		this.direction = direction;
	}

	// 5 points drive method
	public void drive(int howFar) {
		switch (direction) {
		case "N":
			y += howFar;
			break;
		case "S":
			y -= howFar;
			break;
		case "E":
			x += howFar;
			break;
		case "W":
			x -= howFar;
			break;
		}
	}

	// 5 points setters and getters
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public String toString() {
		return "CarID: " + this.hashCode() + " - Current X: " + x
				+ ", Current Y: " + y;
	}
}
```
