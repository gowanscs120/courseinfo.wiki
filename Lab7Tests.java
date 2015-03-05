package edu.sbcc.lab7;

import static org.junit.Assert.assertEquals;

import java.util.HashMap;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class Lab7Tests {

	@Test
	public void testCalculateNgramsFrequencyWithN1() {
		HashMap<String, Integer> actualValue = lab7.calculateNgramsFrequency(
				text1, 1);
		HashMap<String, Integer> expectedValue = new HashMap<String, Integer>();
		expectedValue.put("code", 1);
		expectedValue.put("correct", 1);
		expectedValue.put("in", 1);
		expectedValue.put("Beware", 1);
		expectedValue.put("I", 1);
		expectedValue.put("it", 2);
		expectedValue.put("the", 1);
		expectedValue.put("bugs", 1);
		expectedValue.put("proved", 1);
		expectedValue.put("not", 1);
		expectedValue.put("tried", 1);
		expectedValue.put("of", 1);
		expectedValue.put("above", 1);
		expectedValue.put("have", 1);
		expectedValue.put("only", 1);
		assertEquals(expectedValue, actualValue);

	}

	@Test
	public void testCalculateNgramsFrequencyWithN2() {
		HashMap<String, Integer> actualValue = lab7.calculateNgramsFrequency(
				text1, 2);
		HashMap<String, Integer> expectedValue = new HashMap<String, Integer>();
		expectedValue.put("code", 1);
		expectedValue.put("correct", 1);
		expectedValue.put("in", 1);
		expectedValue.put("Beware", 1);
		expectedValue.put("I", 1);
		expectedValue.put("it", 2);
		expectedValue.put("the", 1);
		expectedValue.put("bugs", 1);
		expectedValue.put("proved", 1);
		expectedValue.put("not", 1);
		expectedValue.put("tried", 1);
		expectedValue.put("of", 1);
		expectedValue.put("above", 1);
		expectedValue.put("have", 1);
		expectedValue.put("only", 1);
		expectedValue.put("it correct", 1);
		expectedValue.put("above code", 1);
		expectedValue.put("bugs in", 1);
		expectedValue.put("I have", 1);
		expectedValue.put("only proved", 1);
		expectedValue.put("the above", 1);
		expectedValue.put("correct not", 1);
		expectedValue.put("proved it", 1);
		expectedValue.put("have only", 1);
		expectedValue.put("Beware of", 1);
		expectedValue.put("code I", 1);
		expectedValue.put("not tried", 1);
		expectedValue.put("tried it", 1);
		expectedValue.put("of bugs", 1);
		expectedValue.put("in the", 1);

		assertEquals(expectedValue, actualValue);

	}

	@Test
	public void testCalculateNgramsFrequencyWithN3() {
		HashMap<String, Integer> actualValue = lab7.calculateNgramsFrequency(
				text2, 3);
		HashMap<String, Integer> expectedValue = new HashMap<String, Integer>();
		expectedValue.put("text for", 1);
		expectedValue.put("test", 1);
		expectedValue.put("Simple boring", 1);
		expectedValue.put("for", 1);
		expectedValue.put("for ngram", 1);
		expectedValue.put("boring text for", 1);
		expectedValue.put("Simple boring text", 1);
		expectedValue.put("Simple", 1);
		expectedValue.put("boring", 1);
		expectedValue.put("boring text", 1);
		expectedValue.put("text for ngram", 1);
		expectedValue.put("for ngram test", 1);
		expectedValue.put("text", 1);
		expectedValue.put("ngram", 1);
		expectedValue.put("ngram test", 1);

		assertEquals(expectedValue, actualValue);

	}

	@Test
	public void testCalculateNgramsFrequencyWithN4() {
		HashMap<String, Integer> actualValue = lab7.calculateNgramsFrequency(
				text3, 4);
		HashMap<String, Integer> expectedValue = new HashMap<String, Integer>();
		expectedValue.put("boring", 1);
		expectedValue.put("boring text", 1);
		expectedValue.put("Simple boring text two", 1);
		expectedValue.put("Simple boring", 1);
		expectedValue.put("boring text two", 1);
		expectedValue.put("text", 1);
		expectedValue.put("two", 1);
		expectedValue.put("text two", 1);
		expectedValue.put("Simple boring text", 1);
		expectedValue.put("Simple", 1);

		assertEquals(expectedValue, actualValue);

		actualValue = lab7.calculateNgramsFrequency(text4, 4);
		expectedValue = new HashMap<String, Integer>();
		expectedValue.put("boring", 1);
		expectedValue.put("text", 1);
		expectedValue.put("boring text", 1);
		assertEquals(expectedValue, actualValue);

	}

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		lab7 = new Lab7();
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	public static Lab7 lab7;
	public static final String text1 = "Beware of bugs in the above code I have only proved it correct not tried it";
	public static final String text2 = "Simple boring text for ngram test";
	public static final String text3 = "Simple boring text two";
	public static final String text4 = "boring text";
}
