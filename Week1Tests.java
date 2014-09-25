package edu.sbcc.hw5;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.fail;

import java.util.ArrayList;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class Week1Tests {

	// ***** ADDRESS BOOK TESTS ***** //
	@Test
	public void testAddressBook() {
		try {
			AddressBook addressBook = new AddressBook();
			assertNotNull(
					"Contact count should be 0 after calling default constructor. Check your default constructor and contact count getter.",
					addressBook.getContactCount());
			assertNull(
					"Your current contact should be null after calling default constructor. Check your default constructor and current contact getter.",
					addressBook.getCurrentContact());
		} catch (Exception e) {
			fail("Something is wrong with your default constructor in your Contact class.");
		}
	}

	@Test
	public void testAddContact() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		addressBook.addContact(contact1);
		Contact contactActual = addressBook.getCurrentContact();
		assertEquals(contact1AsString, contactActual.toString());
		assertEquals(1, addressBook.getContactCount().intValue());
		assertEquals(false, addressBook.isEmpty());

		addressBook = new AddressBook();
		contact1 = new Contact("David", "Gowans", "911", "gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		addressBook.addContact(contact2);
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
		assertEquals(2, addressBook.getContactCount().intValue());
		assertEquals(false, addressBook.isEmpty());
	}

	@Test
	public void testDeleteContact() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		addressBook.addContact(contact2);
		Contact contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
		addressBook.deleteContact();
		assertEquals(1, addressBook.getContactCount().intValue());
		assertEquals(false, addressBook.isEmpty());
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact1AsString, contactActual.toString());
	}

	@Test
	public void testNext() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		addressBook.addContact(contact2);
		Contact contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
		addressBook.next();
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact1AsString, contactActual.toString());
		addressBook.next();
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
	}

	@Test
	public void testPrevious() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		addressBook.addContact(contact2);
		Contact contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
		addressBook.previous();
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact1AsString, contactActual.toString());
		addressBook.previous();
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
	}

	@Test
	public void testIsEmpty() {
		AddressBook addressBook = new AddressBook();
		assertEquals(true, addressBook.isEmpty());
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		addressBook.addContact(contact1);
		assertEquals(false, addressBook.isEmpty());
	}

	@Test
	public void testUpdateContact() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		addressBook.addContact(contact1);
		addressBook.updateContact("First Name", "Arnold");
		Contact contactActual = addressBook.getCurrentContact();
		assertEquals("Arnold", contactActual.getFirstName());

		addressBook.updateContact("Last Name", "Doh");
		contactActual = addressBook.getCurrentContact();
		assertEquals("Doh", contactActual.getLastName());

		addressBook.updateContact("Phone Number", "555-555-5555");
		contactActual = addressBook.getCurrentContact();
		assertEquals("555-555-5555", contactActual.getPhoneNumber());

		addressBook.updateContact("Email Address", "blah@sbcc.edu");
		contactActual = addressBook.getCurrentContact();
		assertEquals("blah@sbcc.edu", contactActual.getEmailAddress());
	}

	@Test
	public void testGetContactCount() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		assertEquals(1, addressBook.getContactCount().intValue());
		addressBook.addContact(contact2);
		assertEquals(2, addressBook.getContactCount().intValue());
	}

	@Test
	public void testGetCurrentContact() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		Contact contactActual = addressBook.getCurrentContact();
		assertEquals(contact1AsString, contactActual.toString());

		addressBook.addContact(contact2);
		contactActual = addressBook.getCurrentContact();
		assertEquals(contact2AsString, contactActual.toString());
	}

	@Test
	public void testSearchForContact() {
		AddressBook addressBook = new AddressBook();
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		Contact contact2 = new Contact("John", "Doe", "555-5555",
				"doe@sbcc.edu");
		addressBook.addContact(contact1);
		addressBook.addContact(contact2);

		ArrayList<Contact> foundContacts = addressBook
				.searchForContact("Gowans");
		assertEquals(1, foundContacts.size());

		foundContacts = addressBook.searchForContact("D");
		assertEquals(2, foundContacts.size());

	}

	// ***** CONTACT TESTS ***** //
	@Test
	public void testContact() {
		try {
			Contact contact1 = new Contact();
			assertNull(
					"Your email address should be null after calling default constructor",
					contact1.getEmailAddress());
			assertNull(
					"Your first name should be null after calling default constructor",
					contact1.getFirstName());
			assertNull(
					"Your last name should be null after calling default constructor",
					contact1.getLastName());
			assertNull(
					"Your phone number should be null after calling default constructor",
					contact1.getPhoneNumber());
		} catch (Exception e) {
			fail("Something is wrong with your default constructor in your Contact class.");
		}
	}

	@Test
	public void testContactStringStringStringString() {
		try {
			Contact contact1 = new Contact("David", "Gowans", "911",
					"gowans@sbcc.edu");
			assertEquals(
					"Something wrong in your custom constructor or first name getter.",
					"David", contact1.getFirstName());
			assertEquals(
					"Something wrong in your custom constructor or last name getter.",
					"Gowans", contact1.getLastName());
			assertEquals(
					"Something wrong in your custom constructor or phone number getter.",
					"911", contact1.getPhoneNumber());
			assertEquals(
					"Something wrong in your custom constructor or email address getter.",
					"gowans@sbcc.edu", contact1.getEmailAddress());
		} catch (Exception e) {
			fail("Something is wrong with your custom constructor in your Contact class.");
		}
	}

	@Test
	public void testGetFirstName() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		assertEquals(
				"Something wrong in your custom constructor or first name getter.",
				"David", contact1.getFirstName());
	}

	@Test
	public void testSetFirstName() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		contact1.setFirstName("Arnold");
		assertEquals(
				"Something wrong in your custom constructor, first name getter, or first name setter.",
				"Arnold", contact1.getFirstName());
	}

	@Test
	public void testGetLastName() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		assertEquals(
				"Something wrong in your custom constructor or last name getter.",
				"Gowans", contact1.getLastName());
	}

	@Test
	public void testSetLastName() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		contact1.setLastName("Arnold");
		assertEquals(
				"Something wrong in your custom constructor, last name getter, or last name setter.",
				"Arnold", contact1.getLastName());
	}

	@Test
	public void testGetPhoneNumber() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		assertEquals(
				"Something wrong in your custom constructor or phone number getter.",
				"911", contact1.getPhoneNumber());
	}

	@Test
	public void testSetPhoneNumber() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		contact1.setPhoneNumber("555-555-5555");
		assertEquals(
				"Something wrong in your custom constructor, phone number getter, or phone number setter.",
				"555-555-5555", contact1.getPhoneNumber());
	}

	@Test
	public void testGetEmailAddress() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		assertEquals(
				"Something wrong in your custom constructor or email address getter.",
				"gowans@sbcc.edu", contact1.getEmailAddress());
	}

	@Test
	public void testSetEmailAddress() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		contact1.setEmailAddress("blah@sbcc.edu");
		assertEquals(
				"Something wrong in your custom constructor, email address getter, or email address setter.",
				"blah@sbcc.edu", contact1.getEmailAddress());
	}

	@Test
	public void testToString() {
		Contact contact1 = new Contact("David", "Gowans", "911",
				"gowans@sbcc.edu");
		assertEquals("message", contact1AsString, contact1.toString());
	}

	// ***** IGNORE ***** //
	@Before
	public void setUp() throws Exception {
		contact1AsString = "First Name: David\nLast Name: Gowans\nPhone Number: 911\nEmail Address: gowans@sbcc.edu";
		contact2AsString = "First Name: John\nLast Name: Doe\nPhone Number: 555-5555\nEmail Address: doe@sbcc.edu";
	}

	@After
	public void tearDown() throws Exception {

	}

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {

	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {

	}

	private String contact1AsString;
	private String contact2AsString;
}
