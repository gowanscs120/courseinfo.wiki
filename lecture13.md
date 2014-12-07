# Lecture 13/14 Notes - Various Topics

We finished the semester up with some various topics that are applicable to real world development.

## Topics

1. Regular Expressions
1. Build Systems - Gradle
1. Big-O Notation
1. GIT - Version Control
1. Hadoop - A Map Reduce Framework

## Regular Expressions

Regular Expressions are all about pattern matching.
You will run into them in your classes and your work.

We discussed using the String classes' split method with respect to regular expressions.
The split method on a string take a regular expression as an argument allowing to easily break apart a string using all kinds of complex patterns.

Example from class:

```java
String someInputString = "The cake is a lie.\nThe cake is truth."
String[] words = someInputString.split("\\s");
System.out.println(Arrays.toString(words));
```

This code snippet will spit a couple of lines of text into words.
The regular expression used is \s which means any whitespace character.
We must escape the \s with an additional \ in a java string as previously discussed.

The output of this code snippet would be:

```bash
[The, cake, is, a, lie., The, cake, is, truth.]
```

This is much easier than all the logic we had to use when doing our ngram analsyis in class and on the midterm.

For more advanced regular expression usage java provides the Pattern and Matcher classes.

Example:

```java
		String someInputString = "The cake is a lie.\nThe cake is truth.";
		Pattern pattern = Pattern.compile("\\w+");
		Matcher matcher = pattern.matcher(someInputString);

		while (matcher.find()) {
			String match = matcher.group();
			System.out.println(match);
		}
```

You pass the regular expression that you want to match against into the static compile method of the Pattern class.
In this case we are providing the regular expression \w+ which means any word character repeated 1 or more times.
You then pass the string you want to match on to the matcher method called on the Pattern instance returned from the compile method.
Calling the find method on a matcher instance will return true if there is another match in the input string or false otherwise.
Calling the group method on the matcher instance will return the most recent match found by the last find call.

The output of this snippet would be:

```bash
The
cake
is
a
lie
The
cake
is
truth
```

This achieves a very similar thing as the previous example of breaking out the words out of a string, but now we don't have any punctuation in the words.

You'll notice that the split method on a string takes a regular expression on what the string will be broken apart on versus the pattern, matcher example uses a regular expression on what pattern should be matched.

In other words, they are like inverses of each other.

You can find a java tutorial on regular expressions [here](https://docs.oracle.com/javase/tutorial/essential/regex/).

## Build Systems

When we compile and run applications many things can be configured to happen, like including third party libraries, packaging up our java application for distribution to other people, or deploying an application to a server.

It becomes cumbersome to manage these tasks manually from eclipse and most development environments like eclipse hide much of this configuration from you.

When we use an environment like eclipse everyone working on the project must configure eclipse (like third party libraries) to be the same.

There is a better solution, and that relies on a robust build system.

There are a number of project management systems out there: ant, maven, and gradle are just a few.

We took a quick look at how to work with Gradle.

Instead of "Java" projects we can make "Gradle" projects.

The primary aspect we looked at was to include third party libraries in a project without having to configure eclipse, other than installing gradle.

To install Gradle in eclipse:

1. Open eclipse.
1. Click on "Help" menu.
1. Click on "Eclipse Marketplace..."
1. Type "gradle" in the search box and press "Enter" on the keyboard.
1. Click "install" on Gradle IDE Pack hit.

That's all there is to installing gradle in eclipse.

Now when you create a new project select "Other..." and search for gradle project.

* You will have to provide a name, and select a "Sample Project".
* Just choose "Java Quickstart".
* When the project first open up you will notice a file named "build.gradle".
* This is the only file you need to make a project a "Gradle" project.
* Inside the default "build.gradle" file you can add lines to the dependency section to include third party libraries.
* To find what lines to add I recommend using a website for searching for third party java libraries like [mvnrepository.com](http://mvnrepository.com/).
* Search in the box for what you are looking for like "aws".
* Click on the link "AWS SDK for Java".
* You will see a history of different versions and you can see how popular each version is.
* Click on the most recent version 1.9.9.
* Click on the Gradle tab.
* Copy the text in the box.
* Past that text into the dependency section in your "build.gradle" file.
* Type "compile" with a space after it right before the line you just pasted.
* Now anyone who has your project can right click the project and select gradle -> refresh dependencies.
* If they do not already have all the aws libraries on their computer gradle will go to the internet and download them.
* No configuration is required in eclipse, they just have to have the build.gradle file.
* Here an example of the dependency section in my "build.gradle" file for developing hadoop applications:

  ```bash
  dependencies {
  	compile 'org.apache.hadoop:hadoop-common:2.4.0'
  	compile 'org.apache.hadoop:hadoop-core:1.2.1'
  	compile group: 'commons-collections', name: 'commons-collections', version: '3.2'
  	compile 'net.sf.opencsv:opencsv:2.3'
  	compile 'com.amazonaws:aws-java-sdk:1.8.8'
  	compile 'com.google.code.gson:gson:2.2.4'

  	testCompile group: 'org.apache.mrunit', name: 'mrunit', version: '1+', classifier: 'hadoop1'
  	testCompile group: 'junit', name: 'junit', version: '4.+'
  }
  ```

Gradle and all project management tools provide a lost more than just dependency management.
You can find more information at [gradle.org](http://gradle.org/).
Gradle also provides a free book on their website.

## Big-O Notation

Big-O Notation in Computer Science is used to compare the worst case efficiency of one algorithm to another.
You will get much more exposure to Big-O notation in other classes.

I provided you with a couple examples in class:

```java
for (int i = 0; i < n; i++) {
  System.out.println(i);
}
```

This algorithm has a worst case of "n" iterations and thus has a big-O notation of O(n).

```java
for (int i = 0; i < n; i++) {
  for (int j = 0; j < m; j++) {
    System.out.println(i);
  }
}
```

This algorithm has a worst case of "n * n" = "n^2" and thus has a big-O notation of O(n^2) or O of n squared.

A good basic starting point for big-O notation can be found [here](http://en.wikipedia.org/wiki/Big_O_notation).

## Git - Version Control

## Hadoop - A map reduce framework
