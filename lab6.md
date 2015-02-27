# Lab 6 - Practice with Loops and Arrays

## Objectives

To get practice with loops and arrays.

Key Concepts:

* Using loops (while, for)
* Arrays

## Setup

1. Create an eclipse java project with the same naming convention `pipelineid-lab6`.
1. Create a package `edu.sbcc.lab6`
1. Copy [Lab6.java](Lab6.java) into your package.
1. Copy [Lab6Tests.java](Lab6Tests.java) into your package.
1. Mouse over one of the `@Test` notation in Lab6Tests.java and select add Junit4...

## Assignment

1. Your task is to implement all the methods in Lab6.java.
1. Read the javadocs on each method to see what to do.
1. Make all tests in Lab6Tests.java pass.

## Hints

1. You can debug a test by using breakpoints and right clicking a test, pick debug.
1. When debugging, be sure to examine the expected value versus the actual value.
1. You can look at the stack trace for a failing test in the JUnit window.

## Grading  

* 2 points for each test passing.

## Code

Lab6.java
```java
package edu.sbcc.lab6;


public class Lab6 {

  /**
   * Implement a method that given an integer value n calculates all squares
   * less than n. Return the values in an array in ascending order.
   *
   * @param n
   *            an integer value
   * @return an array of all the squares less than n in ascending order
   */
  public int[] calculateSquares(int n) {
    // 1. find out how big the array needs to be (loop)
    // 2. make the array - int[] values = new int[size]
    // 3. fill the array with values (value * value < n) (loop)
    return null;
  }

  /**
   * Implement a method that given an integer value n calculates all numbers
   * that are divisible by 10 and less than n. Return the values in an array
   * in descending order.
   *
   * @param n
   *            an integer value
   * @return an array of all the numbers less than n and are divisible by 10
   *         in descending order
   */
  public int[] calculatePostiveTens(int n) {

    // mod operator may be useful - %
    // 5 % 2 gives you the int remainder of 1

    // 1. find out how big the array needs to be (loop)
    // 2. make the array - int[] values = new int[size]

    return null;
  }

  /**
   * Implement a method that given an integer value n calculates all powers of
   * two less than n. Return the values in an array in ascending order.
   *
   * @param n
   *            an integer value
   * @return an array of all the powers of two less than n in ascending order
   */
  public int[] calculatePowersOfTwo(int n) {
    // 1. find out how big the array needs to be (loop)
    // 2. create array
    // 3. fill array with Math.pow(2,counter) < n
    return null;
  }

  /**
   * Implement a method that sums all the integer values between 2 and 100
   * inclusive.
   *
   * @return a sum of all the integers between 2 and 100 inclusive
   */
  public int sumAllNumbersBetweenTwoAndAHundred() {
    // think for loop
    return 0;
  }

  /**
   * Implement a method that sums all the values in a given array that are
   * odd.
   *
   * @param values
   *            a list of integer values
   * @return the sum of all the odd values
   */
  public int sumAllOddNumbers(int[] values) {
    // think for loop - iterate over array
    // mod operator may be helpful
    return 0;
  }
}
```

Lab6Tests.java
```java
package edu.sbcc.lab6;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.BeforeClass;
import org.junit.Test;

public class Lab6Tests {

  @Test
  public void testCalculateSquares() {
    int[] actualValue = lab6.calculateSquares(10);
    int[] expectedValue = { 0, 1, 4, 9 };
    assertEquals(4, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));

    actualValue = lab6.calculateSquares(20);
    expectedValue = new int[] { 0, 1, 4, 9, 16 };
    assertEquals(5, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));

    actualValue = lab6.calculateSquares(100);
    expectedValue = new int[] { 0, 1, 4, 9, 16, 25, 36, 49, 64, 81 };
    assertEquals(10, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));
  }

  @Test
  public void testCalculatePostiveTens() {
    int[] actualValue = lab6.calculatePostiveTens(11);
    int[] expectedValue = { 10, 0 };
    assertEquals(2, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));

    actualValue = lab6.calculatePostiveTens(27);
    expectedValue = new int[] { 20, 10, 0 };
    assertEquals(3, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));

    actualValue = lab6.calculatePostiveTens(105);
    expectedValue = new int[] { 100, 90, 80, 70, 60, 50, 40, 30, 20, 10, 0 };
    assertEquals(11, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));
  }

  @Test
  public void testCalculatePowersOfTwo() {
    int[] actualValue = lab6.calculatePowersOfTwo(10);
    int[] expectedValue = { 1, 2, 4, 8 };
    assertEquals(4, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));

    actualValue = lab6.calculatePowersOfTwo(128);
    expectedValue = new int[] { 1, 2, 4, 8, 16, 32, 64 };
    assertEquals(7, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));

    actualValue = lab6.calculatePowersOfTwo(257);
    expectedValue = new int[] { 1, 2, 4, 8, 16, 32, 64, 128, 256 };
    assertEquals(9, expectedValue.length);
    assertTrue(Arrays.equals(expectedValue, actualValue));
  }

  @Test
  public void testSumAllNumbersBetweenTwoAndAHundred() {
    int actualValue = lab6.sumAllNumbersBetweenTwoAndAHundred();
    int expectedValue = 5049;
    assertEquals(expectedValue, actualValue);
  }

  @Test
  public void testSumAllOddNumbers() {
    int actualValue = lab6.sumAllOddNumbers(new int[] { 0, 1, 2, 3, 4, 5,
        6, 7, 8, 9, 10 });
    int expectedValue = 25;
    assertEquals(expectedValue, actualValue);

    actualValue = lab6
        .sumAllOddNumbers(new int[] { 100, 200, 300, 400, 500 });
    expectedValue = 0;
    assertEquals(expectedValue, actualValue);

    actualValue = lab6.sumAllOddNumbers(new int[] { 1001, 2000, 3001,
        400000000, 500 });
    expectedValue = 4002;
    assertEquals(expectedValue, actualValue);
  }

  public static Lab6 lab6;

  @BeforeClass
  public static void setUpBeforeClass() throws Exception {
    lab6 = new Lab6();
  }
}
```
