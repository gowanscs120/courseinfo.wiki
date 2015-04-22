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

## Question 7

Given the following definition of class Car:

```java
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

## Question 12

(15 points) An armstrong number is a number which equals the sum of each individual digit raised to the number of digits power. For example, 371 is an armstrong number because 3 * 3 * 3 + 7 * 7 * 7 + 1 * 1 * 1 = 371. Write a **method** that returns true if the given number (as a parameter) is an armstrong number, false otherwise. This method should be written for any arbitrary number.

Answer:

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
