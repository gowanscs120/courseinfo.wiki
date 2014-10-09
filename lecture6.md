# Lecture 6 Notes

We went into greater detail with HashMaps.

A HashMap is a class in java that we use to relate one type of object to another type of object.
A HashMap consist of a "key" that is related to some "value".
We discussed an example of relating a company name to the technologies that a company uses.

## Example 1:

```java
HashMap<String,String> companies = new HashMap<String,String>();

companies.put("SBCC",
"Microsoft Word, Microsoft Excel, Eclipse, Mac OS x");

companies.put("HGData", "Eclipse, Ubuntu Server, Microsoft Word");
```

The first line instantiates an instance of a HashMap called companies.
The key is of type `String`. The value is of type `String`.

The second line adds the key `"SBCC"` as a key and `"Microsoft Word, Microsoft Excel, Eclipse, Mac OS x"` as its value.

The third line adds the key `"HGData"` as a key and `"Eclipse, Ubuntu Server, Microsoft Word"` as its value.

To look up a technology list associated with a company:

```java
System.out.println(companies.get("HGData"));
```

This will print out the technology list used by HGData: `"Eclipse, Ubuntu Server, Microsoft Word"`.

To add to the technology list:

```java
String newTechnologies = companies.get("HGData") + ",Microsoft Excel";
companies.put("HGData", newTechnologies);
```

## Example 2:

Instead of continually building up string we can use and type of object as our key or value.

```java
HashMap<String,ArrayList<String>> companies = new HashMap<String,String>();
```

Here we have instantiate an instance of a `HashMap` where the key is of type `String` and the value is of type `ArrayList<String>`.

```java
companies.put("HGData", new ArrayList<String>());
```

Here we have add a new key `"HGData"` with a value of a new instance of `ArrayList<String>` which is empty.

```java
ArrayList<String> technologies = companies.get("HGData");
technologies.add("Eclipse");
technologies.add("Ubuntu Server");
technologies.add("Microsoft Word");
```

Here we have add `"Eclipse"`, `"Ubuntu Server"`, and `"Microsoft Word"` to the `ArrayList` associated with the key `"HGData"`.

We could achieve the exact same thing without the temporary variable `technologies` by "chaining" method calls:

```java
companies.get("HGData").add("Eclipse");
companies.get("HGData").add("Ubuntu Server");
companies.get("HGData").add("Microsoft Word");
```

We can print out the technologies associated with the company `"HGData"` by:

```java
System.out.println(companies.get("HGData"));
```

## Example 3:

Next we discussed how to iterate over the HashMap to go through all the values it contains:

```java
HashMap<String,String> companies = new HashMap<String,String>();

companies.put("SBCC",
"Microsoft Word, Microsoft Excel, Eclipse, Mac OS x");

companies.put("HGData", "Eclipse, Ubuntu Server, Microsoft Word");

for (String key : companies.keySet()) {
  System.out.println("KEY: " + key + " VALUE: " + companies.get(key));
}
```

This will print out the key and value associated with that key for all key/value pairs in the `HashMap` companies.

As usual when iterating over some collection you should use the enhanced for loop above as your first option.

## Example 4:

Finally we talked about how you can check if a `HashMap` contains some key.

```java
HashMap<String,String> companies = new HashMap<String,String>();

companies.put("SBCC",
"Microsoft Word, Microsoft Excel, Eclipse, Mac OS x");

companies.put("HGData", "Eclipse, Ubuntu Server, Microsoft Word");

if (companies.contains("HGData")) {
  System.out.println("Yes we have a record of HGData and the technologies it uses.");
}
```

## In-class Assignment

We had an [in-class assignment](inclassHashMap.md).

One possible solution:

```java
public HashMap<String, Integer> count1Grams(String inputString) {

		// instantiate hashmap to keep track of 1-gram counts
		HashMap<String, Integer> oneGramCounts = new HashMap<String, Integer>();

		// while the input string is not empty
		while (inputString.length() > 0) {
			// find the index of the first space
			Integer indexOfFirstSpace = inputString.indexOf(' ');
			String word = null;
			if (indexOfFirstSpace != -1) {
				// if a space was found
				// extract the first word
				word = inputString.substring(0, indexOfFirstSpace);
				// set the inputString (loop control variable) by stripping off
				// the first word
				inputString = inputString.substring(indexOfFirstSpace + 1);
			} else {
				// we are at the last word
				word = inputString.trim();
				inputString = "";
			}

			// deal with the word
			if (oneGramCounts.containsKey(word)) {
				// hash map already has a count for the word, so increment the
				// count
				oneGramCounts.put(word, oneGramCounts.get(word) + 1);
			} else {
				// hash map does not have the word so add the word and set the
				// count to 1
				oneGramCounts.put(word, 1);
			}
		}

		return oneGramCounts;
	}
```
