package edu.sbcc.hw4;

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
