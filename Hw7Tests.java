package edu.sbcc.hw7;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import edu.sbcc.hw7.solutions.Candy;
import edu.sbcc.hw7.solutions.Checkout;
import edu.sbcc.hw7.solutions.Cookie;
import edu.sbcc.hw7.solutions.IceCream;
import edu.sbcc.hw7.solutions.Sundae;

public class Hw7Tests {

	@Test
	public void testIceCream() {
		DessertItem dessert = new IceCream("Vanilla Ice Cream", 105);
		assertEquals(105, dessert.getCost());
		assertEquals("Vanilla Ice Cream", dessert.getName());
		score += 1;
		System.out.println("You got 2 points for testIceCream()");
	}

	@Test
	public void testIceCreamNegativeCost() {
		try {
			new IceCream("Chocolate Ice Cream", -50);
			fail("You should not be allowed to pass a negative amount into your IceCream constructor.");
		} catch (IllegalArgumentException e) {
			score += 1;
			System.out
					.println("You got 2 points for testIceCreamNegativeCost()");
		}
	}

	@Test
	public void testCookie() {
		DessertItem dessert = new Cookie("Oatmeal Raisin Cookies", 4, 399);
		assertEquals("Oatmeal Raisin Cookies", dessert.getName());
		assertEquals(133, dessert.getCost());
		score += 2;
		System.out.println("You got 2 points for testCookie()");
	}

	@Test
	public void testCookieNegativeNumber() {
		try {
			new Cookie("Oatmeal Raisin Cookies", -4, 399);
			fail("You should not be allowed to pass a negative amount into your Cookie constructor.");
		} catch (IllegalArgumentException e) {
			score += 1;
			System.out
					.println("You got 1 point for testCookieNegativeNumber()");
		}
	}

	@Test
	public void testCookieNegativePrice() {
		try {
			new Cookie("Oatmeal Raisin Cookies", 4, -399);
			fail("You should not be allowed to pass a negative amount into your Cookie constructor.");
		} catch (IllegalArgumentException e) {
			score += 1;
			System.out.println("You got 1 point for testCookieNegativePrice()");
		}
	}

	@Test
	public void testCandy() {
		DessertItem dessert = new Candy("Gummy Worms", 1.33, 89);
		assertEquals("Gummy Worms", dessert.getName());
		assertEquals(118, dessert.getCost());
		score += 2;
		System.out.println("You got 2 points for testCandy()");
	}

	@Test
	public void testCandyNegativeWeight() {
		try {
			new Candy("Gummy Worms", -1.33, 89);
			fail("You should not be allowed to pass a negative amount into your Candy constructor.");
		} catch (IllegalArgumentException e) {
			score += 1;
			System.out.println("You got 1 point for testCandyNegativeWeight()");
		}
	}

	@Test
	public void testCandyNegativePrice() {
		try {
			new Candy("Gummy Worms", 1.33, -89);
			fail("You should not be allowed to pass a negative amount into your Candy constructor.");
		} catch (IllegalArgumentException e) {
			score += 1;
			System.out.println("You got 1 point for testCandyNegativePrice()");
		}
	}

	@Test
	public void testSundae() {
		DessertItem dessert = new Sundae("Vanilla Ice Cream", 105, "Caramel",
				50);
		assertEquals("Vanilla Ice Cream", dessert.getName());
		assertEquals(155, dessert.getCost());
		score += 4;
		System.out.println("You got 4 points for testSundae()");
	}

	// ********** CHECKOUT TESTS ********** //
	@Test
	public void testCheckout() {
		Checkout checkout = new Checkout();
		assertEquals(0, checkout.numberOfItems());
		score += 1;
		System.out.println("You got 1 point for testCheckout()");
	}

	@Test
	public void testEnterItem() {
		Checkout checkout = new Checkout();
		assertEquals(0, checkout.numberOfItems());
		checkout.enterItem(new Candy("Peanut Butter Fudge", 2.25, 399));
		assertEquals(1, checkout.numberOfItems());
		checkout.enterItem(new Sundae("Choc. Chip Ice Cream", 145, "Hot Fudge",
				50));
		assertEquals(2, checkout.numberOfItems());
		score += 1;
		System.out.println("You got 1 point for testEnterItem()");
	}

	@Test
	public void testTotalCost() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new Candy("Peanut Butter Fudge", 2.25, 399));
		checkout.enterItem(new IceCream("Vanilla Ice Cream", 105));
		checkout.enterItem(new Sundae("Choc. Chip Ice Cream", 145, "Hot Fudge",
				50));
		checkout.enterItem(new Cookie("Oatmeal Raisin Cookies", 4, 399));
		assertEquals(1331, checkout.totalCost());
		score += 2;
		System.out.println("You got 2 points for testTotalCost()");
	}

	@Test
	public void testClear() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new IceCream("Strawberry Ice Cream", 145));
		checkout.enterItem(new Sundae("Vanilla Ice Cream", 105, "Caramel", 50));
		checkout.enterItem(new Candy("Gummy Worms", 1.33, 89));
		checkout.enterItem(new Cookie("Chocolate Chip Cookies", 4, 399));
		checkout.enterItem(new Candy("Salt Water Taffy", 1.5, 209));
		checkout.enterItem(new Candy("Candy Corn", 3.0, 109));
		assertEquals(6, checkout.numberOfItems());
		checkout.clear();
		assertEquals(0, checkout.numberOfItems());
		score += 1;
		System.out.println("You got 1 point for testClear()");
	}

	@Test
	public void testTotalTax() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new Candy("Peanut Butter Fudge", 2.25, 399));
		checkout.enterItem(new IceCream("Vanilla Ice Cream", 105));
		checkout.enterItem(new Sundae("Choc. Chip Ice Cream", 145, "Hot Fudge",
				50));
		checkout.enterItem(new Cookie("Oatmeal Raisin Cookies", 4, 399));
		assertEquals(87, checkout.totalTax());
		score += 2;
		System.out.println("You got 2 points for testTotalTax()");
	}

	@Test
	public void testToString() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new IceCream("Strawberry Ice Cream", 145));
		checkout.enterItem(new Sundae("Vanilla Ice Cream", 105, "Caramel", 50));
		checkout.enterItem(new Candy("Gummy Worms", 1.33, 89));
		checkout.enterItem(new Cookie("Chocolate Chip Cookies", 4, 399));
		checkout.enterItem(new Candy("Salt Water Taffy", 1.5, 209));
		checkout.enterItem(new Candy("Candy Corn", 3.0, 109));
		String expectedString = "\t"
				+ DessertShoppe.STORE_NAME
				+ "\n"
				+ "\t--------------------\t\n\n"
				+ "Strawberry Ice Cream                              "
				+ "1.45\nCaramel Sundae with Vanilla Ice Cream             "
				+ "1.55\n1.33 lbs. @ .89/lb. Gummy Worms                   "
				+ "1.18\n4 @ 3.99/dz. Chocolate Chip Cookies               "
				+ "1.33\n1.5 lbs. @ 2.09/lb. Salt Water Taffy              "
				+ "3.14\n3.0 lbs. @ 1.09/lb. Candy Corn                    3.27"
				+ "\n\nTax                                               "
				+ ".77\nGrand Total                                       12.69";

		assertEquals(expectedString, checkout.toString());
		score += 10;
		System.out.println("You got 10 points for testToString()");
	}

	@Test
	public void testFullCheckoutRun() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new Candy("Peanut Butter Fudge", 2.25, 399));
		assertEquals(1, checkout.numberOfItems());
		checkout.enterItem(new IceCream("Vanilla Ice Cream", 105));
		assertEquals(2, checkout.numberOfItems());
		checkout.enterItem(new Sundae("Choc. Chip Ice Cream", 145, "Hot Fudge",
				50));
		assertEquals(3, checkout.numberOfItems());
		checkout.enterItem(new Cookie("Oatmeal Raisin Cookies", 4, 399));
		assertEquals(4, checkout.numberOfItems());
		assertEquals(87, checkout.totalTax());
		assertEquals(1331, checkout.totalCost());

		checkout.clear();
		assertEquals(0, checkout.numberOfItems());

		checkout.enterItem(new IceCream("Strawberry Ice Cream", 145));
		assertEquals(1, checkout.numberOfItems());
		checkout.enterItem(new Sundae("Vanilla Ice Cream", 105, "Caramel", 50));
		assertEquals(2, checkout.numberOfItems());
		checkout.enterItem(new Candy("Gummy Worms", 1.33, 89));
		assertEquals(3, checkout.numberOfItems());
		checkout.enterItem(new Cookie("Chocolate Chip Cookies", 4, 399));
		assertEquals(4, checkout.numberOfItems());
		checkout.enterItem(new Candy("Salt Water Taffy", 1.5, 209));
		assertEquals(5, checkout.numberOfItems());
		checkout.enterItem(new Candy("Candy Corn", 3.0, 109));
		assertEquals(6, checkout.numberOfItems());
		assertEquals(77, checkout.totalTax());
		assertEquals(1192, checkout.totalCost());

		String expected = "\t" + DessertShoppe.STORE_NAME + "\n"
				+ "\t--------------------\t\n\n"
				+ "Strawberry Ice Cream                              1.45"
				+ "\nCaramel Sundae with Vanilla Ice Cream             1.55"
				+ "\n1.33 lbs. @ .89/lb. Gummy Worms                   1.18"
				+ "\n4 @ 3.99/dz. Chocolate Chip Cookies               1.33"
				+ "\n1.5 lbs. @ 2.09/lb. Salt Water Taffy              3.14"
				+ "\n3.0 lbs. @ 1.09/lb. Candy Corn                    3.27"
				+ "\n"
				+ "\nTax                                               .77"
				+ "\nGrand Total                                       12.69";
		assertEquals(expected, checkout.toString());

		score += 15;
		System.out.println("You got 10 points for testFullCheckoutRun()");
	}

	@Test
	public void testSortByCost() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new IceCream("Strawberry Ice Cream", 145));
		checkout.enterItem(new Sundae("Vanilla Ice Cream", 105, "Caramel", 50));
		checkout.enterItem(new Candy("Gummy Worms", 1.33, 89));
		checkout.enterItem(new Cookie("Chocolate Chip Cookies", 4, 399));
		checkout.enterItem(new Candy("Salt Water Taffy", 1.5, 209));
		checkout.enterItem(new Candy("Candy Corn", 3.0, 109));
		String expectedString = "\t"
				+ DessertShoppe.STORE_NAME
				+ "\n"
				+ "\t--------------------\t\n\n"
				+ "Strawberry Ice Cream                              "
				+ "1.45\nCaramel Sundae with Vanilla Ice Cream             "
				+ "1.55\n1.33 lbs. @ .89/lb. Gummy Worms                   "
				+ "1.18\n4 @ 3.99/dz. Chocolate Chip Cookies               "
				+ "1.33\n1.5 lbs. @ 2.09/lb. Salt Water Taffy              "
				+ "3.14\n3.0 lbs. @ 1.09/lb. Candy Corn                    3.27"
				+ "\n\nTax                                               "
				+ ".77\nGrand Total                                       12.69";

		assertEquals(expectedString, checkout.toString());
		checkout.sortByCost();
		expectedString = "\t"
				+ DessertShoppe.STORE_NAME
				+ "\n"
				+ "\t--------------------\t\n\n"
				+ "1.33 lbs. @ .89/lb. Gummy Worms                   "
				+ "1.18\n"
				+ "4 @ 3.99/dz. Chocolate Chip Cookies               "
				+ "1.33\n"
				+ "Strawberry Ice Cream                              "
				+ "1.45\nCaramel Sundae with Vanilla Ice Cream             "
				+ "1.55\n1.5 lbs. @ 2.09/lb. Salt Water Taffy              "
				+ "3.14\n3.0 lbs. @ 1.09/lb. Candy Corn                    3.27"
				+ "\n\nTax                                               "
				+ ".77\nGrand Total                                       12.69";
		assertEquals(expectedString, checkout.toString());

		score += 4;
		System.out.println("You got 4 points for testSortByCost()");
	}

	@Test
	public void testSortByName() {
		Checkout checkout = new Checkout();
		checkout.enterItem(new IceCream("Strawberry Ice Cream", 145));
		checkout.enterItem(new Sundae("Vanilla Ice Cream", 105, "Caramel", 50));
		checkout.enterItem(new Candy("Gummy Worms", 1.33, 89));
		checkout.enterItem(new Cookie("Chocolate Chip Cookies", 4, 399));
		checkout.enterItem(new Candy("Salt Water Taffy", 1.5, 209));
		checkout.enterItem(new Candy("Candy Corn", 3.0, 109));
		String expectedString = "\t"
				+ DessertShoppe.STORE_NAME
				+ "\n"
				+ "\t--------------------\t\n\n"
				+ "Strawberry Ice Cream                              "
				+ "1.45\nCaramel Sundae with Vanilla Ice Cream             "
				+ "1.55\n1.33 lbs. @ .89/lb. Gummy Worms                   "
				+ "1.18\n4 @ 3.99/dz. Chocolate Chip Cookies               "
				+ "1.33\n1.5 lbs. @ 2.09/lb. Salt Water Taffy              "
				+ "3.14\n3.0 lbs. @ 1.09/lb. Candy Corn                    3.27"
				+ "\n\nTax                                               "
				+ ".77\nGrand Total                                       12.69";

		assertEquals(expectedString, checkout.toString());
		checkout.sortByCost();
		expectedString = "\t"
				+ DessertShoppe.STORE_NAME
				+ "\n"
				+ "\t--------------------\t\n\n"
				+ "1.33 lbs. @ .89/lb. Gummy Worms                   "
				+ "1.18\n"
				+ "4 @ 3.99/dz. Chocolate Chip Cookies               "
				+ "1.33\n"
				+ "Strawberry Ice Cream                              "
				+ "1.45\nCaramel Sundae with Vanilla Ice Cream             "
				+ "1.55\n1.5 lbs. @ 2.09/lb. Salt Water Taffy              "
				+ "3.14\n3.0 lbs. @ 1.09/lb. Candy Corn                    3.27"
				+ "\n\nTax                                               "
				+ ".77\nGrand Total                                       12.69";
		assertEquals(expectedString, checkout.toString());
		checkout.sortByName();
		expectedString = "\t"
				+ DessertShoppe.STORE_NAME
				+ "\n"
				+ "\t--------------------\t\n\n"
				+ "3.0 lbs. @ 1.09/lb. Candy Corn                    3.27\n"
				+ "Caramel Sundae with Vanilla Ice Cream             "
				+ "1.55\n"
				+ "4 @ 3.99/dz. Chocolate Chip Cookies               "
				+ "1.33\n"
				+ "1.33 lbs. @ .89/lb. Gummy Worms                   "
				+ "1.18\n"
				+ "1.5 lbs. @ 2.09/lb. Salt Water Taffy              "
				+ "3.14\n"
				+ "Strawberry Ice Cream                              "
				+ "1.45"
				+ "\n\nTax                                               "
				+ ".77\nGrand Total                                       12.69";

		score += 2;
		System.out
				.println("EXTRA CREDIT: You got 2 points for testSortByName()");
	}

	// ********** END CHECKOUT TESTS ********** //

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		score = 0;
	}

	@AfterClass
	public static void tearDownAfterClase() throws Exception {
		System.out.println("You got a total score of " + (int) score + "/50.");
	}

	private static int score;
}
