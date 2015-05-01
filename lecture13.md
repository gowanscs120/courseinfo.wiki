# Lecture 13 - Classpath, Command Line Tools, Gradle, Big-O Notation, Regular Expressions

## Objectives

* Superficial exposure to Relevant CS/Java Topics
* Classpath
* Command Line Tools - javac, java, javdoc
* Using external Libraries
* Gradle
* Big O Notation
* Regular Expressions

## Classpath and Command Line Tools

There are a number of tools that come with Java.

Sometimes, we get spoiled by an IDE and all it does for us.

To expose you to some of the issues an IDE helps us with we discussed the command line tools that Java provides for us.

Additionally, you will at some point need to deal with these issue yourself, and it is will be useful to have the exposure.

We took a simple java file that we created in a basic text editor:

```java
public class SimpleApp {
  public static void main(String[] args) {
    System.out.println("Begin Application...");

    System.out.println("End Application!");
  }
}
```

We saved this code to a file called `SimpleApp.java`.

**Remember: the public class name must match the file name + the `.java` extension.**

In a terminal/command line I navigate to the location that I created the file `SimpleApp.java`.

In class this was achieved with `cd ~/temp`.

When I list the file using `ls`(mac/linux) or `dir`(windows) in this directory all I saw was my `SimpleApp.java` file.

### javac, java, javadoc

To compile the simple java application I use the `javac` command: `javac SimpleApp.java`.

If I get no errors, and I list my files I will see two files: `SimpleApp.java` and `SimpleApp.class`.

The class file is my compiled application in "Bytecode" that I can then run on a JVM.

To do this I use the `java` command: `java SimpleApp` which runs the application.

You can generated web pages, using the `javadoc` command on your java file: `javadoc SimpleApp.java`.

This command will construct webpages documenting your application by parsing out all your javadocs in your code.

Some of the issues we ran into when developing in a basic text editor was:

* figuring out what imports are required to do basic java development
* no help in generating code: setters, getters, constructor, try..catch block etc...

### Including external libraries (Command Line, Eclipse)

If we want to add external libraries to our project we typically do the following:

* google for some solution to a problem: how do I read a file into a string?
* find a simple solution in stack overflow
* Does this use the included java libraries or some third party library like apach commons io.
* If it is a third party library that is not provided we use some search tool like: [mvnrepository.com](http://mvnrepository.com/) and search for the package/library.
* I searched for apache io in class.
* Click through the menus with the correct library and version and finally download jar.

On the command line we can compile and run the project by dynamically adjusting our classpath: `javac -cp ~/Downloads/commons-io-2.4.jar:. SimpleApp.java` and `java ~/Downloads/commons-io-2.4.jar:. SimpleApp`

Our final java code looked like:

```java
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.io.IOException;

/**
* This is my Sample Application.
* @author Arnold David Gowans Jr.
*/
public class SampleApp {

  public static void main(String[] args) {
    System.out.println("Begin Application...");

    File inputFile = new File("test.txt");

    try {
    String fileContent = FileUtils.readFileToString(inputFile);
    } catch (IOException e) {
      e.printStackTrace();
    }

    System.out.println("End Application...");
  }

}
```

This will still throw a run time error if you do not have a "test.txt" file in the same location.

To achieve adding an external library to eclipe you can right click on your project -> "Build Path" -> "Add External Archive ..." and navigate to the downloaded jar.

## Gradle

In the solutions above the downloaded jar must be distributed with your code if you want to work outside your environment. This can cause problems with size when you get a lot of dependencies, and causes problems with sharing your code.

To make life easier we need to learn how to use some kind of project managment/build tool like Gradle.

Instead of creating a "Java Project" in eclipse you can walk through the menus and create a "Gradle Project" selecting the default sample templates.

The only differences are the directory structure and a special file called "build.gradle".

We can easily add dependencies in the build.gradle file in the "dependencies" section.

Now we can go back mvnrepository.com where we download our jar from, and right below the download jar button there is tab labeled "Gradle". Copy the text in the box: `'commons-io:commons-io:2.4'`.

In the dependencies section of your "build.gradle" file, on a new line type: `compile ` and paster your text from mvnrepository.

The dependencies section in your build.gradle file should look like:
```java
dependencies {
    compile group: 'commons-collections', name: 'commons-collections', version: '3.2'
    testCompile group: 'junit', name: 'junit', version: '4.+'
    compile 'commons-io:commons-io:2.4'
}
```

You can add as many dependencies you want to get new libraries into your eclipse.

Additionally, your project is now portable, without distributing all your dependent jars.

Note: You may need to right click your project -> Gradle -> Refresh Dependencies to trigger a download of all jars you need.

Note: Make sure you have Gradle setup on your machine per the "Software Setup" notes in moodle.

## Big O Notation

"Big O notation is the language we use for articulating how long an algorithm takes to run."

I provided you with 3 basic examples:

```java
// O(1) - constant time
System.out.println();
```

```java
// O(n)
for (int i = 0; i < n; i++) {
  System.out.println();
}
```

```java
// O(n^2)
for (int i = 0; i < n; i++) {
  for (int j = 0; j < n; j++) {
    System.out.println()
  }
}
```

Some more real examples using sorting and lookups can be found in the wiki article under the References Section below.

## Regular Expressions

"In theoretical computer science and formal language theory, a regular expression (abbreviated regex or regexp and sometimes called a rational expression) is a sequence of characters that forms a search pattern, mainly for use in pattern matching with strings, or string matching, i.e. "find and replace"-like operations."

The first example we used in java was using the string method spit which until now we had been passing a space character or a comma to split on.
However the split method actually takes a regex. Given that words in a string may be split by newline and tabs and multiple spaces, we can use a regex to break out words of such a string:

```java
String someText = "Computer\t\tscience\nis no more about\t\tcomputers    than astronomy is about telescopes.";
System.out.println(someText);
String[] words = someText.split("\\s+");
for (String word : words) {
  System.out.println(word);
}
```

However this is somewhat limiting and we may need more information like what index match occurs at so that we can highlight the match in a web page or the like.
To get this kind of flexibility we looked at using the `Pattern` and `Matcher` classes:

```java
String someText = "Computer\t\tscience\nis no more about\t\tcomputers    than astronomy is about telescopes.";
Pattern pattern = Pattern.compile("\\w+");
Matcher matcher = pattern.matcher(someText);

// keep finding a match until there aren't any more matches left in someText
while (matcher.find()) {

  // gets the last match found by calling the find method
  String match = matcher.group();

  // getting the start index in the string of the match that was find by the last find call
  int start = matcher.start();
  // getting the end index in the string of the match that was find by the last find call
  int end = matcher.end();

  // highlight the string or do some manipulations
  // ...
}
```


## References

* [Setting up PATH and CLASSPATH variables](https://docs.oracle.com/javase/tutorial/essential/environment/paths.html)
* [Gradle](http://gradle.org/)
* [Big O Notation](http://en.wikipedia.org/wiki/Big_O_notation)
* [General Regex](http://en.wikipedia.org/wiki/Regular_expression)
* [Java Regex](http://docs.oracle.com/javase/7/docs/api/java/util/regex/Pattern.html)
* [Java Regex Tutorial](https://docs.oracle.com/javase/tutorial/essential/regex/)

## Lecture Slides

![Slide 1](cs120lecture13.001.jpg)
![Slide 2](cs120lecture13.002.jpg)
![Slide 3](cs120lecture13.003.jpg)
![Slide 4](cs120lecture13.004.jpg)
![Slide 5](cs120lecture13.005.jpg)
![Slide 6](cs120lecture13.006.jpg)
