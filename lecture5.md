# Lecture 5 Notes

We talked about `if...else` statements, and `while` loops.
We focused on the pitfalls in java with these structures.
We also covered the difference between the `==` and `.equals` with respect to objects.

Example 1:

```java
// Will print out "Some number is positive."
Integer someNumber = 5;
if (someNumber >= 0) {
  System.out.println("Some number is positive.");
} else {
  System.out.println("Some number is negative.");
}
```

Example 2:

```java
// Will print "firstName and secondName refer to the same object."
String firstName = "David";
String secondName = "David";
// does not compare content but whether or not firstName and secondName refer to the same object
if (firstName == secondName) {
  System.out.println("firstName and secondName refer to the same object.");
} else {
  System.out.println("firstName and secondName do not refer to the same object.");
}
```

Example 3:
```java
// Will print "firstName and secondName do not refer to the same object."
String firstName = "David";
String secondName = new String("David");
// does not compare content but whether or not firstName and secondName refer to the same object
if (firstName == secondName) {
  System.out.println("firstName and secondName refer to the same object.");
} else {
  System.out.println("firstName and secondName do not refer to the same object.");
}
```

Example 4:

```java
// Will print "firstName and secondName have the same content."
String firstName = "David";
String secondName = new String("David");
// compares for content equality not object equality
if (firstName.equals(secondName)) {
  System.out.println("firstName and secondName have the same content.");
} else {
  System.out.println("firstName and secondName do not have the same content.");
}
```

Example 5:

```java
Character userChoice = '1'; // initialize to ensure goes into while loop the first time
while (!userChoice.equals('3')) { // condition for breaking out of the loop
  // display a menu with 3 choices
	System.out.print("Select a menu item by entering a number (1-3): ");
	userChoice = in.nextLine().charAt(0); // careful using next(), can leave new line in buffer and loop will execute more than intended
	switch (userChoice) {
	case '1':
	   System.out.println("User picked menu item 1.");
		break;
	case '2':
		System.out.println("User picked menu item 2.");
		break;
	case '3':
		System.out.println("User picked menu item 3. Quitting application. Have a nice day.");
		break;
	default:
		System.out.println("Menu selection must be 1 through 8.");
	}
}
```

Example 6:

```java
// loop will execute 5 times and output will be: 01234
Integer counter = 0; // initialize
while (counter < 5) { // condition check
  System.out.print(counter);
  counter = counter + 1; // increment
}
```

Finally we gave a very brief introduction to Maps, specifically the HashMap class in Java.
HashMap are used to associate one piece of data with another.
Instead of using a zero based index like we do with an ArrayList we use an object reference as the "key" to lookup its associated value.
It is very common to use some String reference as the key.

Example 1:

```java
HashMap<String,String> employees = new HashMap<String,String>();
employees.put("David Gowans", "2,000");
employees.put("John Doe Manager","1,000,000");

System.out.println("David's salary is: " + employees.get("David Gowans"));
```

Example 2:

```java
HashMap<String,String> customFields = new HashMap<String,String>();
customFields.add("zip code", "93110")
```


## Quiz 4

You were assigned a quiz for Chapter 4, and ArrayLists.
Here were some examples of where people had difficulty.

1. Which statement is true about the code snippet below?

  ```java
  ArrayList<String> names = new ArrayList<String>();
  names.add("John");
  names.add("Jerry");
  ArrayList<String> friends = new ArrayList<String>(names);
  names.add("Harry");
  ```
  Select one:
  * a. The final size of names is 2; the final size of friends is 3
  * b. The final size of names is 3; the final size of friends is 3 Incorrect
  * c. Compilation error
  * d. The final size of names is 3; the final size of friends is 2

  The correct answer is d. This is not a case where we have two variables that refer to the same object, like in Chapter 2.
  The names variable refers to a `new` instance of ArrayList.
  The friends variable refers to another entirely `new` instance of Arraylist.
  However, a special constructor is used that copies the data from names into friends.
  They refer to two entirely different instances of ArrayList. We then add "Harry" only to names.
  So names has size 3, and friends has only 2.

  The answer would have been b. if we had done the following:
  ```java
  ArrayList<String> names = new ArrayList<String>();
  names.add("John");
  names.add("Jerry");
  ArrayList<String> friends = names;
  names.add("Harry");
  ```
  Notice the lack of `new` when declaring friends.

1. Assume the variable str has been declared to be a String that has at least one character.  Which is the following represents the last character in str?

  Select one:
  * a. str.charAt (str.length())
  * b. str.lastChar()
  * c. str.substring(str.length())
  * d. str.charAt (str.length() – 1)

  The correct answer is d.
  a. is wrong because str.length() gives you the number of characters in a string and does not refer to an index.
  The string "hello" has 5 characters and "hello".length() would return 5. The first character 'h' has an index of 0. The last character 'o' has an index of 4.
  The charAt method requires you to pass it an index. Thus giving it a 5 will result in an Exception being thrown.
  b. is wrong because there is no lastChar() method.
  c. is wrong for the same reason as a.

1. What is the output of the following code snippet?

  ```java
  ArrayList<Integer> num;
  num.add(4);
  System.out.println(num.size());
  ```

  Select one:
  * a. 1
  * b. 4
  * c. 0
  * d. Error because num is not initialized

  d. is the correct answer.
  Remember to instantiate your objects with the `new` keyword.

1. What is the output of the following statements?

  ```java
  ArrayList<String> names = new ArrayList<String>();
  names.add("Bob");
  names.add(0, "Ann");
  names.remove(1);
  names.add("Cal");
  names.set(2, "Tony");
  for (String s : names)
  {
    System.out.print(s + ", ");
  }
  ```

  Select one:
  * a. Array list bound error
  * b. Ann, Bob
  * c. Cal, Bob, Ann
  * d. Ann, Cal, Tony

  First we instantiate an instance of the ArrayList class and assign a reference to that object to names.
  Then we add "Bob" to the list. Next we add "Ann" at position 0.
  Our list looks like ["Ann", "Bob"] at this point.
  Next we remove whatever is at position 1. Now our list looks like ["Ann"].
  Next we add "Cal" to the list and our list looks like ["Ann", "Cal"].
  We then set position 2 to "Tony". However, we don't yet have a position 2, only 0 and 1.
  Therefore an error is thrown, and answer a. is correct.
  **You can always put code into eclipse and run it and debug it.**
