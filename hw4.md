# Homework 4 - Practice with Math, Strings, Decision and Loops (20 points)

## Objectives

To get practice with Math, Strings, Decisions and Loops in Java.

Key Concepts:

* Basic math operations
* if statements
* while loop

## Setup

1. Create an eclipse java project with the same naming convention `pipelineid-hw4`.
1. Create a package `edu.sbcc.hw4`
1. Copy [Homework4.java](Homework4.java) into your package.
1. Copy [Homework4Tests.java](Homework4Tests.java) into your package.
1. Mouse over one of the `@Test` notation in Homework4Tests.java and select add Junit4...

## Assignment

1. Your task is to implement all the methods in Homwork4.java.
1. Read the javadocs on each method to see what to do.
1. Make all tests in Homework4Tests.java pass.

## Hints

1. You can debug a test by using breakpoints and right clicking a test, pick debug.
1. When debugging, be sure to examine the expected value versus the actual value.
1. You can look at the stack trace for a failing test in the JUnit window.

## Grading  

* 2 points for each test passing.

## Code

Homework4.java
```java
package edu.sbcc.hw5;

public class Homework4 {

  /**
   * Implement this method. Given some measurement in inches, this method will
   * return the measurement in centimeters. There are 25.4 millimeters per
   * inches.
   *
   * CHAPTER 4
   *
   * @param inches
   *            the number of inches to convert
   * @return the number of millimeters
   */
  public double convertInchesToMillimeters(double inches) {
    // TODO
    return 0.0;
  }

  /**
   * Implement this method. Given 4 integer numbers, find the second largest
   * number. If the two largest numbers are the same number just return that
   * number. If the second largest and third largest number are the same
   * number return that number.
   *
   * CHAPTER 5
   *
   * @param number1
   *            the first number
   * @param number2
   *            the second number
   * @param number3
   *            the third number
   * @param number4
   *            the fourth number
   * @return the second largest number
   */
  public int findSecondLargestNumber(int number1, int number2, int number3,
      int number4) {
    // TODO
    return 0;
  }

  /**
   * Implement this method. Given the drive letter (C), the path
   * (\Windows\System), the file name (Readme), and the extension (txt) return
   * the fully qualified domain name (C:\\Windows\System\Readme.txt).
   *
   * CHAPTER 4 & 5
   *
   * @param drive
   *            the letter of the drive
   * @param path
   *            the path to the file location
   * @param filename
   *            the name of the file
   * @param extenstion
   *            the extension of the file
   * @return the fully qualified domain name
   */
  public String findFQDN(String drive, String path, String filename,
      String extension) {
    // TODO
    return null;
  }

  /**
   * Implement this method. Given a list of numbers as a string ("1,3,5,9")
   * return a list of months as a string ("January,March,May,September").
   *
   * CHAPTER 4, 5, & 6
   *
   * @param numbers
   *            list of numbers as a string separated by commas
   * @return list of months as a string separated by commas
   */
  public String findMonths(String numbers) {
    // TODO
    return null;
  }

  /**
   * Implement this method. Given the cost of a new car, the estimated miles
   * driven per year, the estimated gas price, the efficiency of the car in
   * miles per gallons, and the estimated resale value of the car after 5
   * years, compute the total cost of owning the car for 5 years.
   *
   * CHAPTER 4
   *
   * @param costOfANewCar
   *            the cost of a new car
   * @param estimatedMilesDrivenPerYear
   *            the estimated miles driven per year
   * @param estimatedGasPrice
   *            the estimated gas price
   * @param efficiencyInMilesPerGallon
   *            the efficiency of the car in miles per gallon
   * @param estimatedResaleValueAfter5Years
   *            the estimated resale value after 5 years
   * @return
   */
  public double findCostOfOwnershipOfACarAfter5Years(double costOfANewCar,
      double estimatedMilesDrivenPerYear, double estimatedGasPrice,
      double efficiencyInMilesPerGallon,
      double estimatedResaleValueAfter5Years) {
    // TODO
    return 0.0;
  }

  /**
   * Implement this method. Given a number return a string represent the sign
   * of that number: "positive", "negative", or "zero".
   *
   * CHAPTER 5
   *
   * @param number
   * @return
   */
  public String findSign(int number) {
    // TODO
    return null;
  }

  /**
   * Implement this method. Given a number less than ten billion, return how
   * many digits are in that number (12 has 2 digits, 29838 has 5 digits,
   * etc...).
   *
   * CHAPTER 4 & 5
   *
   * @param number
   *            a number less than ten billion
   * @return the number of digits in the number
   */
  public int findNumberOfDigits(int number) {
    // TODO
    return 0;
  }

  /**
   * Implement this method. Given 3 numbers, return a string "all the same",
   * "all different", or "neither".
   *
   * CHAPTER 5
   *
   * @param number1
   *            the first number
   * @param number2
   *            the second number
   * @param number3
   *            the third number
   * @return "all the same", "all different", or "neither"
   */
  public String threeNumbersDeduper(int number1, int number2, int number3) {
    // TODO
    return null;
  }

  /**
   * Implement this method. Given 3 arbitrary strings, sort them
   * lexicographically and return a String representing the list of sorted
   * strings separated by commas. Example: Given "Charlie" "Able" "Baker" this
   * method should return "Able,Baker,Charlie".
   *
   * CHAPTER 5
   *
   * @param string1
   *            the first string
   * @param string2
   *            the second string
   * @param string3
   *            the third string
   * @return a string representing an ordered list of strings separated by
   *         commas
   */
  public String sortStrings(String string1, String string2, String string3) {
    // TODO
    return null;
  }

  /**
   * Implement this method. Given a card code, this method will return the
   * full description of the card. A card code consists of a single character
   * value and a single character suit. Possible value codes: A = "Ace", 2 ...
   * 10 = Card values, J = "Jack", Q = "Queen", K = "King". Possible suit
   * codes: D = "Diamonds", H = "Hearts", S = "Spades", C = "Clubs". If an
   * invalid code is passed in, "Unknown" should be returned
   *
   * CHAPTER 5
   *
   * @param cardCode
   *            the code of the card (AH)
   * @return the full description of the card (Ace of Hearts)
   */
  public String findCardDescription(String cardCode) {
    // TODO
    return null;
  }

}
```

Homework4Tests.java
```java
package edu.sbcc.hw5;

import static org.junit.Assert.assertEquals;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class Homework4Tests {

  @Test
  public void testConvertInchesToMillimeters() {

    double inches = 5.4;
    double actualValue = homework5.convertInchesToMillimeters(inches);
    double expectedValue = 137.16;
    assertEquals(expectedValue, actualValue, 0.0001);

    inches = 2.4;
    actualValue = homework5.convertInchesToMillimeters(inches);
    expectedValue = 60.96;
    assertEquals(expectedValue, actualValue, 0.0001);

    inches = 128.12;
    actualValue = homework5.convertInchesToMillimeters(inches);
    expectedValue = 3254.248;
    assertEquals(expectedValue, actualValue, 0.0001);

    score += 2;
  }

  @Test
  public void testFindSecondLargestNumber() {

    int actualValue = homework5.findSecondLargestNumber(1, 2, 3, 4);
    int expectedValue = 3;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSecondLargestNumber(1, 2, 2, 4);
    expectedValue = 2;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSecondLargestNumber(-1000, 10000, -5, -5);
    expectedValue = -5;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSecondLargestNumber(-1, -2, -3, -4);
    expectedValue = -2;
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testFindFQDN() {

    String actualValue = homework5.findFQDN("C", "\\Program Files",
        "Readme", "txt");
    String expectedValue = "C:\\\\Program Files\\Readme.txt";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findFQDN("D", "\\Users\\david\\gowans",
        "grades", "xls");
    expectedValue = "D:\\\\Users\\david\\gowans\\grades.xls";
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testFindMonths() {

    String actualValue = homework5.findMonths("1,2,3,4");
    String expectedValue = "January,February,March,April";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findMonths("12,4,10,1");
    expectedValue = "December,April,October,January";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findMonths("5,9");
    expectedValue = "May,September";
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testFindCostOfOwnershipOfACarAfter5Years() {

    double actualValue = homework5.findCostOfOwnershipOfACarAfter5Years(
        30000.0, 10000.0, 4.00, 25, 5000.0);
    double expectedValue = 33000.0;
    assertEquals(expectedValue, actualValue, 0.001);

    actualValue = homework5.findCostOfOwnershipOfACarAfter5Years(30000.0,
        20000.0, 4.00, 25, 5000.0);
    expectedValue = 41000.00;
    assertEquals(expectedValue, actualValue, 0.001);

    actualValue = homework5.findCostOfOwnershipOfACarAfter5Years(30000.0,
        20000.0, 3.00, 25, 5000.0);
    expectedValue = 37000.0;
    assertEquals(expectedValue, actualValue, 0.001);

    actualValue = homework5.findCostOfOwnershipOfACarAfter5Years(70000.0,
        10000.0, 3.00, 25, 45000.0);
    expectedValue = 31000.0;
    assertEquals(expectedValue, actualValue, 0.001);

    actualValue = homework5.findCostOfOwnershipOfACarAfter5Years(70000.0,
        20000.0, 3.00, 25, 45000.0);
    expectedValue = 37000.0;
    assertEquals(expectedValue, actualValue, 0.001);

    actualValue = homework5.findCostOfOwnershipOfACarAfter5Years(70000.0,
        20000.0, 5.00, 25, 45000.0);
    expectedValue = 45000.0;
    assertEquals(expectedValue, actualValue, 0.001);

    score += 2;
  }

  @Test
  public void testFindSign() {

    String actualValue = homework5.findSign(5);
    String expectedValue = "positive";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSign(538742);
    expectedValue = "positive";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSign(-1);
    expectedValue = "negative";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSign(-3874927);
    expectedValue = "negative";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findSign(0);
    expectedValue = "zero";
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testFindNumberOfDigits() {

    int actualValue = homework5.findNumberOfDigits(23892);
    int expectedValue = 5;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findNumberOfDigits(1);
    expectedValue = 1;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findNumberOfDigits(-2382929);
    expectedValue = 7;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findNumberOfDigits(-12);
    expectedValue = 2;
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.findNumberOfDigits(140);
    expectedValue = 3;
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testThreeNumbersDeduper() {

    String actualValue = homework5.threeNumbersDeduper(1, 1, 1);
    String expectedValue = "all the same";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.threeNumbersDeduper(1, 2, 3);
    expectedValue = "all different";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.threeNumbersDeduper(-100, -100, -100);
    expectedValue = "all the same";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.threeNumbersDeduper(1, 2, 1);
    expectedValue = "neither";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.threeNumbersDeduper(3, 1, 1);
    expectedValue = "neither";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.threeNumbersDeduper(-111, -111, 1);
    expectedValue = "neither";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.threeNumbersDeduper(-1, -11, -111);
    expectedValue = "all different";
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testSortStrings() {

    String actualValue = homework5.sortStrings("David", "Gowans", "CS 120");
    String expectedValue = "CS 120,David,Gowans";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.sortStrings("david", "Gowans", "CS 120");
    expectedValue = "CS 120,Gowans,david";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.sortStrings("hello", "world", "java");
    expectedValue = "hello,java,world";
    assertEquals(expectedValue, actualValue);

    actualValue = homework5.sortStrings("java", "world", "hello");
    expectedValue = "hello,java,world";
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  @Test
  public void testFindCardDescription() {

    String cardCode = getRandomCardCode();
    String actualValue = homework5.findCardDescription(cardCode);
    String expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    cardCode = getRandomCardCode();
    actualValue = homework5.findCardDescription(cardCode);
    expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    cardCode = getRandomCardCode();
    actualValue = homework5.findCardDescription(cardCode);
    expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    cardCode = getRandomCardCode();
    actualValue = homework5.findCardDescription(cardCode);
    expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    cardCode = getRandomCardCode();
    actualValue = homework5.findCardDescription(cardCode);
    expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    cardCode = getRandomCardCode();
    actualValue = homework5.findCardDescription(cardCode);
    expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    cardCode = getRandomCardCode();
    actualValue = homework5.findCardDescription(cardCode);
    expectedValue = cardCodes.get(cardCode);
    assertEquals(expectedValue, actualValue);

    score += 2;
  }

  public static Homework4 homework5;
  public static int score;
  public static Map<String, String> cardCodes;

  @BeforeClass
  public static void setUpBeforeClass() throws Exception {
    // homework5 = new Homework5(); TODO
    homework5 = new Homework4Solution();
    cardCodes = new HashMap<String, String>();
    populateCardCodes();
    score = 0;
  }

  @AfterClass
  public static void tearDownAfterClass() throws Exception {
    System.out.println("Your final score is: " + score + "/20");
  }

  @Before
  public void setUp() throws Exception {
  }

  @After
  public void tearDown() throws Exception {
  }

  public static void populateCardCodes() {
    for (int i = 1; i < 5; i++) {
      String charSuit = null;
      String descriptionSuit = null;
      switch (i) {
      case 1:
        charSuit = "D";
        descriptionSuit = "Diamonds";
        break;
      case 2:
        charSuit = "H";
        descriptionSuit = "Hearts";
        break;
      case 3:
        charSuit = "S";
        descriptionSuit = "Spades";
        break;
      case 4:
        charSuit = "C";
        descriptionSuit = "Clubs";
        break;
      }
      for (int j = 1; j < 14; j++) {
        String charValue = null;
        String descriptionValue = null;
        switch (j) {
        case 1:
          charValue = "A";
          descriptionValue = "Ace";
          break;
        case 11:
          charValue = "J";
          descriptionValue = "Jack";
          break;
        case 12:
          charValue = "Q";
          descriptionValue = "Queen";
          break;
        case 13:
          charValue = "K";
          descriptionValue = "King";
          break;
        default:
          charValue = Integer.toString(j);
          descriptionValue = Integer.toString(j);
          break;
        }

        cardCodes.put(charValue + charSuit, descriptionValue + " of "
            + descriptionSuit);
      }
    }
  }

  public static String getRandomCardCode() {
    String[] suitCodes = { "D", "H", "S", "C" };
    String[] valueCodes = { "A", "2", "3", "4", "5", "6", "7", "8", "9",
        "10", "J", "Q", "K" };

    Random generator = new Random();
    return valueCodes[generator.nextInt(13)]
        + suitCodes[generator.nextInt(4)];

  }
}
```
