# Lecture 6 Notes

We finished our discussion on decisions by looking at the `switch` statement.
We covered the basics of loops and arrays.
We talked about using UML class diagrams to show how one class relates to another.
We briefly introduced ArrayLists and HashMaps.

1. switch statement
1. while loops - emphasizing the common mistakes made with while loops
1. for loops - emphasizing the common mistakes made with for loops
1. arrays - emphasizing arrays as objects, and storing objects in arrays
1. enhanced for loop - the go to loop for iterating through all the elements in a collection
1. ArrayList - introduction to Lists
1. HashMap - introduction to Maps
1. UML - how objects relate

## switch statement

Switch statements are often a more convenient way of representing an `if..else` statement.

You `switch` on the variable that you want to do a comparison on and then provide a block of code for the different values that variable can have.

The switch statement only works on some of the primitives like `int` and `char`, plus one reference type `String`.

Examples:

```java
int month = 1;
switch (month) {
case 1:
	System.out.println("January");
	break;
case 2:
	System.out.println("February");
	break;
default:
	System.out.println("Number provided does not belong to a month");
}
```

Don't forget the break statements. The switch statement will only match the first case and then fall through to the next break.

If you forget a break for you case the code will continue implementing until the next break or the end of the switch statement.

It is a very common error to forget break statements.

## while loops

A while loop is often used as way a to repeat some code until some breaking condition.
Although they can be used for counter controlled loops, for loops are much safer for this purpose.
While loops should be used when this kind of iteration is not required.

while loops have 3 problem areas where common mistakes are made:

1. initializes of your control condition
1. the condition
1. breaking condition possible (inifinite loop)

Example:

```java
Scanner in = new Scanner(System.in);

char userInput = 'd'; // ensure your control variable is initialized (Problem area 1)

while (userInput != 'q') { // make sure you condition does what you expect it 2 (Problem area 2)
  System.out.print("Please enter q to quit: ");
  String input = in.nextLine();
  userInput = input.charAt(0); // make sure you allow for a breaking condition (Problem area 3)
}
```

```java
// will extract the names out of someString of arbitray length
String someString = "David, Gowans, Donald, Knuth";
while (someString.length() != 0) {
  String name = null;
  int indexOfComma = someString.indexOf(',');
  if (indexOfComma != -1) {
    name = someString.substring(0, indexOfComma);
    someString = someString.substring(indexOfComma + 1).trim();
  } else {
    name = someString;
    someString = "";
  }
  System.out.println(name);
}
```

## for loops

For loops are a much safer way to do a set number of iterations.
The initialization step is required, and the incrementation is required, possibly saving your code from two possible problem areas.

** Do not get fancy with your for loops. The code is unreadable and difficult to debug. **

Example:

```java
for (int i = 0; i < 10; i++) {
  System.out.println(i);
}
```

** This is one of the exceptions where you can use a single character variable, usually `i`, `j`, or `k`, and you can use the post increment operator safely. **

Be sure you can walk through a loop similar to the one above with different initializations, different comparisons, and different incrementation.

You should be able to tell me what loops like this will output to the screen on an exam without an IDE like eclipse.

## arrays

Arrays are a data structure to store multiple values in one variable with a zero based integer index.

Arrays in Java are object, therefore we must instantiate an instance of an Array. The syntax is a little different then we are used to.

```java
// declare the array with the type of values it will hold with square brackets
int[] someArrayOfIntegers;

// use the new keyword along with the type of value the array will hold and the number of values it can hold
someArrayOfIntegers = new int[5];
```

Java has many methods that can operate on array objects.

A common attribute to access is the `length` attribute.

```java
int[] someArrayOfIntegers = new int[5];

// will load all the cells in the array with the value 10
for (int i = 0; i < someArrayOfIntegers.length; i++) {
  someArrayOfIntegers[i] = 10;
}
```

Do not confuse the `length` attribute of an array object with the `lenght()` method call on a String object.

You can also instantiate and initialize an array in one step with curly braces:

```java
// instantiates an array object of size 5, and set the corresponding cells to the value 1, 2, 3, 4, 5
// remember arrays are 0 indexed so the cell 0 will have 1, and so on
int[] someArrayOfIntegers = {1,2,3,4,5}
```

You can also have an array hold reference types:

```java
// intantiates an array object of size 5 that can hold cars
Car[] cars = new Car[5];

for (int i = 0; i < cars.length; i++) {
  cars[i] = new Car();
}
```

Since each cell of `cars` is itself an object we can call methods on each cell:

```java
for (int i = 0; i < cars.length; i++) {
  cars[i].accelerate(); // will accelerate each car in the array
}
```

## enhanced for loop

Since the standard for loop can still be prone to errors we have a very safe and simple way to iterate through all the value in an array, called the enhanced for loop.

Example:

```java
for (Car car : cars) {
  car.accelerate();
}
```

In the above the `car` variable is a temporary variable that will take on the value of each Car object in the array of `cars`.

The structure is: `for (` + type of an individual item in the array + a variable name (usually the singular version of the array) + `:` + name of the array + `) { code }`.

The problem with arrays is that you must know the size of the array before you can instantiate it. If you want to add another item to an array that is already full you must create a new bigger array, copy all the value from the old array to the new, and then update your variable reference to the new array.

The `Arrays` class has a host of helper methods to help you with working with arrays, like sorting, copying, etc...

For example, you cannot just print out an array using `System.out.print(someArray)`. The Array class does not have a meaningful implementation of the `toString` method and thus the array must first be converted to a string.

Example:

```java
System.out.println(someArray); // will print out the hash code of the array object

System.out.println(Arrays.toString(someArray)); // will print out the value in the array
```

## lists

Lists are very much like arrays but much easier to use, and will auto size without you doing anything but adding another value to the list.

We discussed a specific kind of list called an `ArrayList`. Like arrays, ArrayLists use zero based indexing.

Example:

```java
// instantiate an instance of an array list that can hold integers
ArrayList<Integer> someArrayList = new ArrayList<Integer>();
```

The first thing you will notice is a new syntax with the `less than`, `greater than` symbols.
We are using something called "generics" here and you must specify the type of values the list can hold within these symbols.

The other thing you will notice is that the type a List can hold must be a reference type. Therefore, it does not support primitive data types like int.
You must use their wrapper counter parts like Integer.

Lists have all kinds of helpful methods that you should familiarize yourself with. To get started we looked at how to add items to a list, and how to get items out of a list.

Examples

```java
// instantiate an instance of an array list
ArrayList<Car> cars = new ArrayList<Car>();

// add a car
cars.add(new Car());

// get the car at index 0
Car carFromIndex0 = cars.get(0);
```

Lists can be printed out normally:

```java
System.out.println(cars); // will print out the values in the list (if the objects in the list do not have a meaningful `toString` method implementation it will print out their hash codes.)
```

## maps

Maps are somewhat similar to ArrayLists, but instead of using an Integer index that is managed for you, you can use any object type as an "index".

We call this index in this case a "key". The value that the "key" refers to is still just a "value";

As such with maps, you must specify the type of the "key" AND the type of the "value".

We looked at a specific type of map called a `HashMap`.

Example:

```java
// instantiate and instance of HashMap with keys being strings, and the
// values being integers
HashMap<String, Integer> wordCounts = new HashMap<String, Integer>();

String someString = "some arbitrary string of text that repeats some of the words in the text";

// lets populate our map with the number of time each word occurs in the
// above string

// first separate out the words into an array
String[] words = someString.split(" ");

// lets process the words keep track of our counts of each word in our
// map
for (String word : words) {
  // find if a word is already in the map using the word as a key
  if (wordCounts.get(word) == null) {
    // word doesn't exist in the map so lets add it and set the
    // frequency to 1
    wordCounts.put(word, 1);
  } else {
    // word already exists and has a count
    int frequency = wordCounts.get(word); // returns the current
                        // count of that word
    frequency += 1; // increment the count
    wordCounts.put(word, frequency); // update the map with the new
                      // frequency
  }
}

System.out.println(wordCounts);
```

## uml

We learned the next step in our UML class diagrams by looking at how objects relate to one another.

We draw some kind of line between our classes (layer cakes).

There are different kinds of lines based what kind of relationship we want to represent and therefore what code is generated from our UML.

The most basic kind of line represents a "dependency" is a dashed line. This used if any class refers to another class in any way.

I usually draw all my dependencies in my class diagram first. I then go back through the diagram and look at if I can find a more specific type of relationship.

The next relationship we discussed was "association" which represents the "has a" relationship between a class.

In the AddressBook homework we have an association to represent that an AddressBook "has a" Contact. We use the star next to the line to represent multiplicity.
That means that an AddressBook "has" zero or more Contacts.

![address book UML](umlAddressBook.jpeg)

This "has a" relationship is "one way" meaning a Contact cannot have an AddressBook as shown by the arrow.

This "has a" relationship is also labeled with a meaningful name like a variable "contacts".

"contacts" will become an instance variable of the AddressBook class.

## Lecture Slides

![slide1](cs120lecture6.001.png)
![slide2](cs120lecture6.002.png)
![slide3](cs120lecture6.003.png)
![slide4](cs120lecture6.004.png)
![slide5](cs120lecture6.005.png)
![slide5](cs120lecture6.006.png)
![slide5](cs120lecture6.007.png)
