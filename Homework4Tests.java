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
