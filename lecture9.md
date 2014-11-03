# Lecture 9 Notes

We covered the midterm questions and briefly introduced Inheritance.
You can view the inheritance details in the Lecture 10 Notes.

## Midterm Questions

1. What is the output of the following code snippet:

  ```java
  String outputString = new String();
  for (int i = 3; i <= 11; i += 2) {
  	outputString = outputString + i + ",";
  }
  outputString = outputString.substring(0, outputString.length() - 1);
  System.out.println(outputString);
  ```

  1. `3,5,7,9,11`
  1. 3,5,7,9,11,
  1. 3,5,7,9
  1. 3,5,7,9,
  1. 3,5,7,9,11,13

2. Given the following definition of class Circle:

  ```java
  public class Circle {
  	public Circle(double radius) {
  		this.radius = radius;
  	}
  	public double calculateArea() {
  		double radius = 2.0;
  		return 3.14 * radius * radius;
  	}
  	private double radius;
  }
  ```

  what is the output of the following code snippet:

  ```java
  Circle circle = new Circle(1.0);
  System.out.println(circle.calculateArea());
  ```

  1. 12.56
  1. 3.14
  1. Code does not compile.
  1. 6.28
  1. None of the above.

3. What is the output of the following code snippet assuming 1 2 q is entered into the console and the enter/return key is pressed:

  ```java
  Scanner in = new Scanner(System.in);
  boolean quit = false;
  while (!quit) {
  	String input = in.next();
  	switch (input) {
  	case "1":
  		System.out.print("1");
  		break;
  	case "2":
  		System.out.print("2");
  		break;
  	case "q":
  		System.out.print("good bye");
  		quit = true;
  		break;
  	default:
  		System.out.print("3");
  		break;
  	}
  }
  ```

  1. 123
  1. 123good bye
  1. 12good bye
  1. 12good bye3
  1. None of the above.

4. What is the output of the following code snippet:

  ```java
  int counter = 10;
  while (counter >= 3) {
  	System.out.print(counter);
  	counter = counter - 2;
  }
  ```

  1. 1086
  1. 864
  1. 10741
  1. 1074
  1. None of the above.

5. What is the output of the following code snippet:

  ```java
  for (int i = 100; i > 94; i -= 3) {
  	System.out.print(i);
  }
  ```
  1. 10097
  1. 10096
  1. Code does not compile.
  1. 1009794
  1. None of the above.

6. What is the output of the following code snippet:

  ```java
  HashMap<String, String> map = new HashMap<String, String>();
  map.put("cat", "Meow");
  map.put("ape", "Squeak");
  map.put("dog", "Woof");
  map.put("bat", "Squeak");
  System.out.println("What sound does a fox make? " + map.get("fox"));
  ```

  1. What sound does a fox make? Meow
  1. What sound does a fox make? Squeak
  1. What sound does a fox make? Woof
  1. What sound does a fox make? Tatachichi
  1. None of the above.

7. What is the output of the following code snippet:

  ```java
  HashMap<String, String> map = new HashMap<String, String>();
  map.put("cat", "Meow");
  map.put("ape", "Squeak");
  map.put("dog", "Woof");
  map.put("bat", "Squeak");
  for (String key : map.keySet()) {
  	System.out.print(map.get(key) + ", ");
  }
  System.out.print(";");
  ```

  1. cat, ape, dog, bat;
  1. cat, ape, dog, bat, ;
  1. Meow, Squeak, Woof, Squeak;
  1. Meow, Squeak, Woof, Squeak, ;
  1. None of the above.

8. Given the following definition of class Contact:

  ```java
  public class Contact {
  	public Contact(String firstName, String lastNam1. {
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

  what is the output of the following code snippet:

  ```java
  ArrayList<Contact> famousComputerScientists = new ArrayList<Contact>();
  famousComputerScientists.add(new Contact("Donald", "Knuth"));
  famousComputerScientists.add(new Contact("Richard", "Helm"));
  for (Contact contact : famousComputerScientists) {
  	System.out.print(contact.getLastName() + ", "
  		+ contact.getFirstName() + ";");
  }
  ```

  1. Donald, Knuth;Richard, Helm;
  1. Richard, Helm;Donald, Knuth;
  1. Helm, Richard;Knuth, Donald;
  1. Knuth, Donald;Helm, Richard;
  1. None of the above.

9. Given the definition of class Contact from problem 8 what is the output of the following code snippet:

  ```java
  Contact contact = new Contact("Bruce", "Lee");
  System.out.print("First Name: " + Contact.getFirstName());
  System.out.print(", Last Name: " + contact.getLastName());
  ```

  1. First Name: Lee, Last Name: Bruce
  1. First Name: Bruce, Last Name: Lee
  1. Code does not compile.
  1. First Name: , Last Name:
  1. None of the above.

10. Given the following definition of class BankAccount:

  ```java
  public class BankAccount {
  	public BankAccount(double balanc1. {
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

  1. Current Balance: 125.0
  1. Current Balance: 425.0
  1. Current Balance: 200.0
  1. Current Balance: 175.0
  1. Code does not compile.

11. Given the definition of class BankAccount from problem 10, what is the output of the following code snippet:

  ```java
  BankAccount savings = new BankAccount();
  savings.deposit(50.00);
  BankAccount checking = new BankAccount(savings.getBalance());
  savings.deposit(25.00);
  BankAccount moneyMarket = new BankAccount(savings.getBalance());
  moneyMarket.deposit(125.00);
  BankAccount retirement = new BankAccount(checking.getBalance());
  retirement.deposit(75.00);
  System.out.println("Current Balance: " + retirement.getBalance());
  ```

  1. Current Balance: 200.0
  1. Current Balance: 50.0
  1. Current Balance: 75.0
  1. Current Balance: 125.0
  1. Code does not compile.

12. If 10 is given as input into the console and the enter/return key is pressed, what will be the output of the following code snippet:

  ```java
  ArrayList<String> futureMonths = new ArrayList<String>();
  Scanner in = new Scanner(System.in);
  int month = in.nextInt();
  switch (month) {
  	case 1:
  		futureMonths.add("January");
  	case 2:
  		futureMonths.add("February");
  	case 3:
  		futureMonths.add("March");
  	case 4:
  		futureMonths.add("April");
  	case 5:
  		futureMonths.add("May");
  	case 6:
  		futureMonths.add("June");
  	case 7:
  		futureMonths.add("July");
  	case 8:
  		futureMonths.add("August");
  	case 9:
  		futureMonths.add("September");
  	case 10:
  		futureMonths.add("October");
  	case 11:
  		futureMonths.add("November");
  	case 12:
  		futureMonths.add("December");
  		break;
  	default:
  		break;
  }
  if (futureMonths.isEmpty()) {
  	System.out.println("Invalid month number");
  } else {
  	System.out.println(futureMonths);
  }
  ```

  1. Invalid month number
  1. Snippet will not compile due to syntax error.
  1. [October]
  1. [October, November, December]
  1. None of the above.

13. (10 points) Given a string of arbitrary length composed of bigrams separated by commas, write a code snippet that prints out each bigram. An n-gram is a contiguous sequence of n items from a given sequence of text or speech.

  You can ONLY use the following methods from the String class:

  substring(int start) - returns a new string from the given start index to the end of the string

  substring(int start, int en1. - returns a new string from the given start index up to and not including the end index

  indexOf(char character) - returns the index of the first occurrence of the given character or -1 if the character is not found

  Example Input: “Einstein We,cannot solve,our problems,with the,same thinking,we used,when we,created them”

  Example Output:

  Einstein We
  cannot solve
  our problems
  with the
  same thinking
  we used
  when we
  created them

14. (20 points) Given the following UML Class Diagram:

  Implement these two classes.

  A deck consists of 52 cards, 13 cards per suit. There are four suits: “Diamonds”,”Clubs”,”Hearts”,”Spades”. There are 13 values: 1 through 13. Don’t worry about the names “Jack”, “Queen”, “King”, “Ace”, just use the values 1 through 13.

  The instance variable “cards” should be implemented as an instance of ArrayList.

  Additionally, the Deck class should have a default constructor that populates the cards into the cards instance variable. The Card class should have all setters and getters implemented.

  HINTS:

  If you have a variable counter that takes on the value from 0 to 51 and you want to get four sets of values from 1 to 13 as a String you can use:

  value = "" + (counter % 13 + 1);

  To get a random number between 0 and the current size of the deck you can use:

  int index = (int) (Math.random() * cards.size());

15. (10 points) Write a code snippet that instantiates and populates a hash map to relate integer values 1 through 5 to their spelled out names “one” through “five”:

  1 -> one
  2 -> two
  3 -> three
  4 -> four
  5 -> five
