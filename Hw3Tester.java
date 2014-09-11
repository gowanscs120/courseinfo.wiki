package edu.sbcc.hw3;

import org.junit.Assert;
import org.junit.Test;

public class Hw3Tester {

	@Test
	public void testBookConstructor() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		Assert.assertEquals("Fellowship of the Ring", book.getTitle());
		Assert.assertEquals("J.R.R. Tolkien", book.getAuthor());
		Assert.assertEquals("George Allen && Unwin", book.getPublisher());
	}

	@Test
	public void testSetTitle() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		book.setTitle("The Hobbit");
		Assert.assertEquals("The Hobbit", book.getTitle());
	}

	@Test
	public void testSetAuthor() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		book.setAuthor("David Gowans");
		Assert.assertEquals("David Gowans", book.getAuthor());
	}

	@Test
	public void testSetPublisher() {
		Book book = new Book("Fellowship of the Ring", "J.R.R. Tolkien",
				"George Allen && Unwin");
		book.setPublisher("David Gowans");
		Assert.assertEquals("David Gowans", book.getPublisher());
	}

	@Test
	public void testSetTrilogyName() {
		Trilogy trilogy = new Trilogy();
		trilogy.setName("The Lord of the Rings");
		Assert.assertEquals("The Lord of the Rings", trilogy.getName());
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
	}

}
