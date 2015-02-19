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
