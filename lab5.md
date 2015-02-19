# Lab 5 - Practice with Math, Strings, Decision

## Objectives

To get practice with Math, Strings, Decisions in Java.

Key Concepts:

* Basic math operations
* if statements

## Setup

1. Create an eclipse java project with the same naming convention `pipelineid-lab5`.
1. Create a package `edu.sbcc.lab5`
1. Copy [Lab5.java](Lab5.java) into your package.
1. Copy [Lab5Tests.java](Lab5Tests.java) into your package.
1. Mouse over one of the `@Test` notation in Lab5Tests.java and select add Junit4...

## Assignment

1. Your task is to implement all the methods in Lab5.java.
1. Read the javadocs on each method to see what to do.
1. Make all tests in Lab5Tests.java pass.

## Hints

1. You can debug a test by using breakpoints and right clicking a test, pick debug.
1. When debugging, be sure to examine the expected value versus the actual value.
1. You can look at the stack trace for a failing test in the JUnit window.

## Grading  

* 2 points for each test passing.

## Code

Lab5.java
```java
package edu.sbcc.lab5;

public class Lab5 {

  /**
   * Implement this method. Given 3 integer numbers, find the largest of three
   * numbers. You can assume all three numbers are different.
   *
   * @param number1
   *            the first number
   * @param number2
   *            the second number
   * @param number3
   *            the third number
   *
   * @return the second largest number
   */
  public int findLargestNumber(int number1, int number2, int number3) {
    // TODO
    return 0;
  }

  /**
   * Implement this method which takes a binary number as a string like "111",
   * and return the decimal value of the binary number. You can assume the
   * binary number does not exceed 4 digits and is at least 1 digit.
   *
   * @param binaryNumber
   *            a binary number as a string
   * @return the decimal value of the binary number
   */
  public long convertBinaryToDecimal(String binaryNumber) {
    // TODO
    return 0;
  }

  /**
   * Implement this method which takes a comma separated name in the form
   * "Last Name, First Name", and returns the reverse "First Name, Last Name".
   *
   * @param name
   *            a name in the form "Last Name, First Name"
   * @return the reversed name in the form "First Name, Last Name"
   */
  public String reverseName(String name) {
    // TODO
    return null;
  }

  /**
   * Implement this method that takes the temperate as a string with C for
   * Celsius and F for Fahrenheit. Return whether water is liquid, solid, or
   * gaseous at the given temperature at sea level.
   *
   * @param temperature
   *            as a double + space + C for Celsius or F for Fahrenheit
   * @return "liquid", "solid", or "gaseous"
   */
  public String stateDetector(String temperature) {
    // TODO
    return null;
  }

  /**
   * Implement this method that takes a letter grade A,B,C,D, or F and
   * possibly followed by a + or -, and returns a numeric value. The numeric
   * values are 4,3,2,1, and 0. There is no F+ or F-. A + increases the
   * numeric value by 0.3, and - decreases it by 0.3. However, an A+ has a
   * value of 4.0.
   *
   * @param letterGrade
   *            a letter grade like A or B+ or C-
   * @return the numeric value of the grade
   */
  public double convertLetterGrade(String letterGrade) {
    // TODO
    return 0.0;
  }

}
```

Lab5Tests.java
```java
package edu.sbcc.lab5;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.Test;

public class Lab5Tests {

  @Test
  public void testFindLargestNumber() {
    int actualValue = lab5.findLargestNumber(1, 2, 3);
    int expectedValue = 3;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.findLargestNumber(1, 2, 4);
    expectedValue = 4;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.findLargestNumber(-1000, 10000, -5);
    expectedValue = 10000;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.findLargestNumber(-2, -3, -4);
    expectedValue = -2;
    assertEquals(expectedValue, actualValue);
  }

  @Test
  public void testConvertBinaryToDecimal() {
    long actualValue = lab5.convertBinaryToDecimal("1111");
    long expectedValue = 15;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.convertBinaryToDecimal("111");
    expectedValue = 7;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.convertBinaryToDecimal("10");
    expectedValue = 2;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.convertBinaryToDecimal("001");
    expectedValue = 1;
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.convertBinaryToDecimal("0");
    expectedValue = 0;
    assertEquals(expectedValue, actualValue);
  }

  @Test
  public void testReverseName() {
    String actualValue = lab5.reverseName("Gowans, David");
    String expectedValue = "David, Gowans";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.reverseName("Knuth, Donald");
    expectedValue = "Donald, Knuth";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.reverseName("Gates, Bill");
    expectedValue = "Bill, Gates";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.reverseName(null);
    expectedValue = null;
    assertEquals(expectedValue, actualValue);
  }

  @Test
  public void testStateDetector() {
    String actualValue = lab5.stateDetector("213 F");
    String expectedValue = "gaseous";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.stateDetector("105 C");
    expectedValue = "gaseous";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.stateDetector("100 F");
    expectedValue = "liquid";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.stateDetector("50 C");
    expectedValue = "liquid";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.stateDetector("-100 F");
    expectedValue = "solid";
    assertEquals(expectedValue, actualValue);

    actualValue = lab5.stateDetector("-100 C");
    expectedValue = "solid";
    assertEquals(expectedValue, actualValue);
  }

  @Test
  public void testConvertLetterGrade() {
    double actualValue = lab5.convertLetterGrade("A+");
    double expectedValue = 4.0;
    assertEquals(expectedValue, actualValue, 0.00001);

    actualValue = lab5.convertLetterGrade("A");
    expectedValue = 4.0;
    assertEquals(expectedValue, actualValue, 0.00001);

    actualValue = lab5.convertLetterGrade("B-");
    expectedValue = 2.7;
    assertEquals(expectedValue, actualValue, 0.00001);

    actualValue = lab5.convertLetterGrade("C+");
    expectedValue = 2.3;
    assertEquals(expectedValue, actualValue, 0.00001);

    actualValue = lab5.convertLetterGrade("D-");
    expectedValue = 0.7;
    assertEquals(expectedValue, actualValue, 0.00001);

    actualValue = lab5.convertLetterGrade("F");
    expectedValue = 0;
    assertEquals(expectedValue, actualValue, 0.00001);
  }

  public static Lab5 lab5;

  @BeforeClass
  public static void setUpBeforeClass() throws Exception {
    lab5 = new Lab5();
  }
}
```
