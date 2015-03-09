# Lecture 7 Notes

We continued our discussion of ArrayLists and HashMaps.

Key Objectives:

* toString
* ArrayList key concepts:
  * get
  * add
  * copying an ArrayList
* HashMap key concepts:
  * get
  * put
  * iterate over keys
  * iterate over values

## toString method

We discussed a "special" method called toString(). If you provide a toString() method for any of your classes you can use `System.out.println` to print out a string representation of your object instead of just its hash code.

We will see why this works when we discuss inheritance.

The toString method has the following structure:

```java
public String toString() {
  return "string representation of object";
}
```

Example:

```java
public class Car {

  private int velocity;

  public Car(int velocity) {
    this.velocity = velocity;
  }

  public String toString() {
    return "This car is going " + velocity + " miles per hour.";
  }
}
```

You can then easily print out the representation of any car object:

```java
Car myCar = new Car(5);
System.out.println(myCar);
// will output: This car is going 5 miles per hour.
```

## ArrayList

We next continued our discussion on ArrayLists and reiterated the basics of adding value and getting values from an ArrayList:

```java
ArrayList<String> names = new ArrayList<String>();
names.add("David"); // add name to list
names.add("Donald"); // add name to list
// order is preserved

System.out.println(names.get(0)); // print out the first value in the list by getting index 0
```

You can also copy a list by passing it into the constructor of a new list. Be sure not to confuse this with reassignment of an array list to a new variable.

```java
ArrayList<String> names = new ArrayList<String>();
names.add("David"); // add David to the list

ArrayList<String> moreNames = names; // references the same list (notice no `new` keyword)
moreNames.add("Donald"); // will add Donald to the list (both moreNames and names point to the same list)

System.out.println(names.get(1)); // will print out Donald

// to make a copy of a list you must use `new`
ArrayList<String> namesCopy = new ArrayList<String>(names);
namesCopy.add("Dean"); // will add Dean to the list namesCopy which is different than list referenced by names and moreNames
```

These concepts caused some confusion on the reading quiz so be sure you practice them and understand them. They will be on the exam.

We then continued our discussion of BlackJack to show how to make a list of our own objects (same as strings, but be sure you understand):

```java
public class Card {
  private String suit;
  private String value;

  public Card(String suit, String value) {
    this.suit = suit;
    this.value = value;
  }

  // setters and getters ...
}
```

```java
public class Deck {

	private ArrayList<Card> cards;

	public Deck() {
		cards = new ArrayList<Card>();
		for (int i = 0; i < 4; i++) {
			String suit = "";
			switch (i) {
			case 0:
				suit = "Diamonds";
				break;
			case 1:
				suit = "Spades";
				break;
			case 2:
				suit = "Hearts";
				break;
			case 3:
				suit = "Clubs";
				break;
			}

			for (int j = 0; j < 13; j++) {
				String valueAsString = null;
				int value = j + 1;
				switch (value) {
				case 1:
					valueAsString = "Ace";
				case 11:
					valueAsString = "Jack";
					break;
				case 12:
					valueAsString = "Queen";
					break;
				case 13:
					valueAsString = "King";
					break;
				default:
					valueAsString = Integer.toString(value);
					break;
				}

				cards.add(new Card(suit, valueAsString));
			}
		}
	}

	public Card dealCard() {
		int randomCardIndex = (int) Math.random() * cards.size();
		return cards.remove(randomCardIndex);
	}
}
```

## HashMap

We continued our discussion on HashMaps. First we reiterated the basics of HashMaps. HashMaps are similar to to ArrayList except:

* HashMaps do not have an integer index but values are access through a "key" which can be of any reference type
* HashMaps are not ordered like ArrayLists
* HashMaps use put(key, value) to insert a new record, or update an old record
* HashMaps use get(key) to get a value out

Example:

```java
HashMap<String, Integer> wordCounts = new HashMap<String, Integer>();
wordCounts.put("some", 1);
wordCounts.put("name", 2);

Integer nameCount = wordCounts.get("name");
System.out.println(nameCount);
```

Sometimes we don't know the key associated with a value but we can still iterate over all the keys:

```java
HashMap<String, Integer> wordCounts = new HashMap<String, Integer>();
for (String key : wordCounts.keySet()) {
  System.out.println(wordCounts.get(key));
}
```

## Midterm

The midterm exam will be composed of approximately 10 multiple choice questions and approximately 4 questions that will require coding.

The multiple choice questions will be similar to the quiz questions with emphasis on analyzing code.

The coding questions will emphasize String manipulation, ArrayLists, HashMaps, Classes, and Objects.

The last coding question will include UML (layer cakes), coding up classes with attributes and behaviors, and using instances of your classes.

Recommendations:

* Make sure you have completed and understand the homework assignments.
* Make sure you review your quizes.
* Make sure you review the lecture notes.

Content will be inclusive Chapter 1 - 7 plus HashMaps.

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

A sample midterm has been provided in Moodle for practice. The questions on the sample midterm were from last semester's actual midterm.
