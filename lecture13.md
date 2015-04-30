# Lecture 13 - Classpath, Command Line Tools, Gradle, Big-O Notation, Regular Expressions

## Objectives

* Superficial exposure to Relevant CS/Java Topics
* Classpath
* Command Line Tools - javac, java, javdoc
* Command Line Arguments
* Using external Libraries
* Gradle
* Big-O Notation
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

### Including external libraries (Command Line, Java)

## Gradle

## Big-O Notation

## Regular Expressions

## References

* [Setting up PATH and CLASSPATH variables](https://docs.oracle.com/javase/tutorial/essential/environment/paths.html)

## Lecture Slides

![Slide 1](cs120lecture13.001.jpg)
![Slide 2](cs120lecture13.002.jpg)
![Slide 3](cs120lecture13.003.jpg)
![Slide 4](cs120lecture13.004.jpg)
![Slide 5](cs120lecture13.005.jpg)
![Slide 6](cs120lecture13.006.jpg)
