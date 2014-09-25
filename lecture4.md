# Lecture 4 Notes

We started our discussion on more familiar topics including the basics of input and output, string manipulation, and lists in Java.

The emphasis was on:

1. Strings and how to manipulate strings in Java
1. Getting input from a user using Scanner
1. Lists in Java, similar to arrays but easier

Examples of String manipulation:

Strings are 0 indexed.
The substring index is inclusive for the starting position and exclusive for the ending position.
Strings are immutable, that is they cannot be changed. We are always creating new strings whenever we call a method on a String object.

```java
String name = "Gowans, David"; // create a string
Integer commaIndex = name.indexOf(','); // get the index of the ','
String firstName = name.substring(commaIndex + 2); // start at the d and go to the end of the name string, "David"
String lastName = name.substring(0, commaIndex); // start at the beginning and go to the comma but don't include the comma, "Gowans"
String nameWithoutComma = name.replaceAll(',', ' '); // create a string without the comma "Gowans David"
System.out.println(firstName.length()); // prints out 5
System.out.println(firstName.charAt(firstName.length())) // runtime error, print out the character at index 5 (there is no index 5)
System.out.println(firstName.charAt(firstName.length() - 1)) // prints out 'd'
```

Examples of using Scanner:

System.in refers to the console or command line.
```java
Scanner in = new Scanner(System.in);
System.out.print("What is your age: "); // always prompt your user for input with print not println
Integer myAge = in.nextInt(); // get the next Integer input from the user and store it in the variable myAge
System.out.print("What is your name: ") // prompt the user
String name = in.nextLine(); // get the user's name as a string and store it in the variable name
String phoneNumber = inNext(); // be careful with this one as it will read up to the first white space character and leave any remaining characters typed for the input statement including a newline character
```

Examples of using Lists:

We introduced Lists as the more familiar array counterpart from previous classes.
ArrayLists are 0 indexed and typed.
```java
ArrayList<String> groceryList = new ArrayList<String>(); // instantiate a new instance of an ArrayList that holds strings and is name groceryList
groceryList.add("eggs"); // add a string to the list
groceryList.add("milk"); // add a string to the list
groceryList.add("bread"); // add a string to the list
groceryList.remove("eggs"); // remove an item from the list
System.out.println(groceryList); // print out the contents of the list, ["milk", "bread"]
for (String item : grocerList) { // for each item in the grocery list
  System.out.print(item.substring(0,1)); // print out the first character
} // output looks like "mb" - m for milk (no newline) and b for bread
groceryList.set(0,"eggs"); // change the item at the 0 index to "eggs" - our list now looks like ["eggs", "bread"]
System.out.println(groceryList.get(1)); // prints out the item at index 1 - "bread"
```

## Quiz 3

We had quiz 3 which was the same material on classes and objects from last week.
