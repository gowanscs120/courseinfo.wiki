# Lecture 10 Notes

## Topics:

1. Understand the basics of inheritance in Java
1. UML
1. Super classes and Sub classes
1. using `extends`
1. super

## Understanding the basics of inheritance

We discussed a new relation ship between classes.
Previously all our relationships were **"has a"** relationships.
Example: A Deck has 52 Cards. This is a **"has a"** relationship between a Deck and a Card.

We now learned a new relationship called an **"is a"** relationship.
Example: A Dog is an Animals. This is an **"is a "** relationship between a Dog and an Animal.

*You can view the slides at the bottom of these notes for more examples.*

## UML

We discussed some new UML arrows to capture our new knowledge.

Up to this point we have been using the dependency arrow which essentially captues the very generic relationship that one class uses another. This relationship can usually be more specific to show **"has a"** relationship and **"is a"** relationships.

I will show some diagrams to display the different kinds of arrows you can use.
I have left out behaviors and attributes to keep the diagrams small.

1. Dependency - very generic, one class depends on another

  ![dependency](dependency.png)

1. Association - "has a", **this is the one we will use for this course** since it allows code generation; an instance variable will be created for the name of the association meaning we don't also have to include an attribute in Deck.

  ![association](association.png)

1. Aggregation - "has a", more specific than an Association; the difference between aggregation and composition has to do with life time of the related object. You will not be tested on this. If a Card could exist outside of the life time of the Deck it would be an aggregation.

  ![aggregation](aggregation.png)

1. Composition - "has a", more specific than an Associaiton; If a Card could only exist as long as a Deck exists it would be a composition; to put it another way if you destroy a deck it would destroy all cards related to a deck it would be a composition relationship. You will not be tested on this.

  ![composition](composition.png)

1. Generalization - "is a", notice the direction of the arrow.

  ![inheritance](inheritance.png)

## Super class and Sub class, Using Extends

The terms super class and sub class are used to further describe the relationship between two classes that have an "is a" relationship.

In our Animal and Dog example. The Animal is the super class and the Dog is the sub class. The dog inherits all the attributes and behaviors of an Animal.

The super class is always the more general class and the sub class is always the more specific class.

The code would like:

```java
public class Animal {
  // attributes and behaviors of Animal
}

public class Dog extends Animal {
  // additional attributes and behaviors that a Dog has that an Animal does NOT
}
```

## super

The keyword super has two uses:

1. a call to the super class constructor.

  ```java
  public class Dog {
    public Dog(String name) {
      super(name);
    }
  }
  ```

  When you do not provide a call to the `super()` constructor the Java compiler will insert a call to the no argument constructor.

1. a reference to the super class to make method calls from your super class

  ```java
  public class Dog {
    public String toString() {
      return super.toString() + "\nI am a dog.\n";
    }
  }
  ```

## Code from Class

```java
public class Main {

	public static void main(String[] args) {

		Animal someAnimal = new Animal("Ducky 1");
		System.out.println(someAnimal.toString());

		Animal someOtherAnimal = new Badger();
		System.out.println(someOtherAnimal.toString());

		HighBidStrategy bidStrategy = new HighBidStrategy();
		bidStrategy.connect();
		bidStrategy.loadBids();
		System.out.println("Recommended bid: " + bidStrategy.analyze());

		LowBidStrategy anotherBidStrategy = new LowBidStrategy();
		anotherBidStrategy.connect();
		anotherBidStrategy.loadBids();
		System.out.println("Recommended bid: " + anotherBidStrategy.analyze());

		AnalysisStrategy someGeneralStrategy = new HighBidStrategy();
		someGeneralStrategy.connect();
		someGeneralStrategy.loadBids();
		someGeneralStrategy.analyze();
		System.out.println("Recommended bid: " + someGeneralStrategy.analyze());

		someGeneralStrategy = new LowBidStrategy();
		someGeneralStrategy.connect();
		someGeneralStrategy.loadBids();
		someGeneralStrategy.analyze();
		System.out.println("Recommended bid: " + someGeneralStrategy.analyze());
	}

}

public class Animal {

	public Animal(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String toString() {
		return "This animal's name is: " + name;
	}

	private String name;
}

public class Badger extends Animal {

	public Badger() {
		super("Badger 1");
	}

	public String toString() {
		return super.toString() + "I am a badger";
	}

}

public abstract class AnalysisStrategy {

	private AmazonEC2Client client;

	public void connect() {
		client = new AmazonEC2Client();
	}

	public void loadBids() {
		DescribeSpotPriceHistoryResult result = client
				.describeSpotPriceHistory();
		List<SpotPrice> spotPriceHistory = result.getSpotPriceHistory();
		bids = new ArrayList<String>();
		for (SpotPrice spotPrice : spotPriceHistory) {
			bids.add(spotPrice.getSpotPrice());
		}

		System.out.println(bids);
	}

	public abstract String analyze();

	public ArrayList<String> getBids() {
		return bids;
	}

	public void setBids(ArrayList<String> bids) {
		this.bids = bids;
	}

	private ArrayList<String> bids;

}

public class HighBidStrategy extends AnalysisStrategy {

	public String analyze() {
		double highBid = 0.01;
		for (String bid : getBids()) {
			double currentBid = Double.parseDouble(bid);
			if (currentBid > highBid) {
				highBid = currentBid;
			}
		}

		return Double.toString(highBid);
	}

}

public class LowBidStrategy extends AnalysisStrategy {

	public String analyze() {

		double lowestBid = 2.4;

		for (String bid : getBids()) {
			double currentBid = Double.parseDouble(bid);
			if (currentBid < lowestBid) {
				lowestBid = currentBid;
			}
		}

		return Double.toString(lowestBid);
	}
}

```

## Lecture Slides

![Slide 1](inheritanceLecture.001.jpg)
![Slide 2](inheritanceLecture.002.jpg)
![Slide 3](inheritanceLecture.003.jpg)
![Slide 4](inheritanceLecture.004.jpg)
