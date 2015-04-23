package edu.sbcc.hw7;

/**
 * Utility class with constants and helper methods.
 * 
 * Edited by Arnold David Gowans Jr.
 * 
 * @author Suzanne Balik
 */
public class DessertShoppe {

	public final static double TAX_RATE = 6.5; // 6.5%
	public final static String STORE_NAME = "The Cake is A Lie Shop";
	public final static int MAX_ITEM_NAME_SIZE = 25;
	public final static int COST_WIDTH = 6;

	/**
	 * Right pads an input string so that the output of a receipt is structured
	 * in columns. Will ensure that the given string is padded with spaces and
	 * the new string is a total of two times the max item name size.
	 * 
	 * @param input
	 *            the string you want to right pad
	 * @return the newly padded string
	 */
	public static String padString(String input) {
		return String.format("%1$-" + (MAX_ITEM_NAME_SIZE * 2) + "s", input);
	}

	/**
	 * Converts cents into dollars and cents. Would convert 119 cents into 1.19.
	 * 
	 * @param cents
	 *            the total number of cents
	 * @return a string representation of the dollars and cents
	 */
	public static String cents2dollarsAndCents(int cents) {

		String dollarsAndCentsString = "";

		if (cents < 0) {
			dollarsAndCentsString += "-";
			cents *= -1;
		}

		int dollars = cents / 100;
		cents = cents % 100;

		if (dollars > 0) {
			dollarsAndCentsString += dollars;
		}

		dollarsAndCentsString += ".";

		if (cents < 10) {
			dollarsAndCentsString += "0";
		}

		dollarsAndCentsString += cents;

		return dollarsAndCentsString;
	}
}
