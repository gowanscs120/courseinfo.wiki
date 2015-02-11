package edu.sbcc.hw3;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class Hw3Tester {

	@Test
	public void testBookConstructor() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		Assert.assertEquals("Fellowship of the Ring", book.getTitle());
		Assert.assertEquals("J.R.R. Tolkien", book.getAuthor());
		Assert.assertEquals("George Allen && Unwin", book.getPublisher());
		score = score + 1;
	}

	@Test
	public void testSetTitle() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		book.setTitle("The Hobbit");
		Assert.assertEquals("The Hobbit", book.getTitle());
		score = score + 1;
	}

	@Test
	public void testSetAuthor() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		book.setAuthor("David Gowans");
		Assert.assertEquals("David Gowans", book.getAuthor());
		score = score + 1;
	}

	@Test
	public void testSetPublisher() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		book.setPublisher("David Gowans");
		Assert.assertEquals("David Gowans", book.getPublisher());
		score = score + 1;
	}

	@Test
	public void testSetTrilogyName() {
		Trilogy trilogy = new Trilogy();
		trilogy.setName("The Lord of the Rings");
		Assert.assertEquals("The Lord of the Rings", trilogy.getName());
		score = score + 1;
	}

	@Test
	public void testSetBook1() {
		Book book1 = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");

		Trilogy trilogy = new Trilogy();
		trilogy.setBook1(book1);
		trilogy.setName("The Lord of the Rings");

		Book actualBook = trilogy.getBook1();
		Assert.assertEquals(book1.getTitle(), actualBook.getTitle());
		Assert.assertEquals(book1.getAuthor(), actualBook.getAuthor());
		Assert.assertEquals(book1.getPublisher(), actualBook.getPublisher());

		score = score + 1;
	}

	@Test
	public void testSetBook2() {
		Book book2 = new Book("The Two Towers", "J.R.R. Tolkien",
				"George Allen && Unwin");
		Trilogy trilogy = new Trilogy();
		trilogy.setBook2(book2);
		trilogy.setName("The Lord of the Rings");

		Book actualBook = trilogy.getBook2();
		Assert.assertEquals(book2.getTitle(), actualBook.getTitle());
		Assert.assertEquals(book2.getAuthor(), actualBook.getAuthor());
		Assert.assertEquals(book2.getPublisher(), actualBook.getPublisher());

		score = score + 1;
	}

	@Test
	public void testSetBook3() {
		Book book3 = new Book("The Return of the King", "J.R.R. Tolkien",
				"George Allen && Unwin");
		Trilogy trilogy = new Trilogy();
		trilogy.setBook3(book3);
		trilogy.setName("The Lord of the Rings");

		Book actualBook = trilogy.getBook3();
		Assert.assertEquals(book3.getTitle(), actualBook.getTitle());
		Assert.assertEquals(book3.getAuthor(), actualBook.getAuthor());
		Assert.assertEquals(book3.getPublisher(), actualBook.getPublisher());

		score = score + 1;
	}

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		score = 0;
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		System.out.println("Test Score = " + score + "/8");
		System.out
				.println("The final 2 points for the assignment will be graded manually.");
		System.out
				.println("1 point for comments. Your code must always be commented");
		System.out
				.println("1 point for your nouns and verbs list. Be sure to include this in your eclipse project that you zip and submit.");
	}

	private static int score;
}
