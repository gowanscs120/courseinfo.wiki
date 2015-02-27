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
