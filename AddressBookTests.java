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

public class AddressBookTests {

  // ***** ADDRESS BOOK TESTS ***** //
  @Test
  public void testAddContact() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    assertEquals(1, addressBook.getContactCount().intValue());
    assertEquals(contact1, addressBook.getCurrentContact());

    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact2);
    assertEquals(2, addressBook.getContactCount().intValue());
    assertEquals(contact2, addressBook.getCurrentContact());

    score += 3;
  }

  @Test
  public void testDeleteContact() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    assertEquals(contact1, addressBook.getCurrentContact());

    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact2);
    assertEquals(contact2, addressBook.getCurrentContact());

    Contact contact3 = new Contact("Jane", "Doe", "555-5555",
        "doe2@sbcc.edu");
    addressBook.addContact(contact3);
    assertEquals(contact3, addressBook.getCurrentContact());

    assertEquals(3, addressBook.getContactCount().intValue());

    // delete current contact (contact3)
    addressBook.deleteContact();
    assertEquals(2, addressBook.getContactCount().intValue());

    assertEquals(contact1, addressBook.getCurrentContact());

    // delete current contact (contact1)
    addressBook.deleteContact();
    assertEquals(1, addressBook.getContactCount().intValue());
    assertEquals(contact2, addressBook.getCurrentContact());

    // delete last contact in list (contact2)
    addressBook.deleteContact();
    assertEquals(0, addressBook.getContactCount().intValue());
    assertEquals(true, addressBook.isEmpty());

    // delete from empty list
    try {
      addressBook.deleteContact();
    } catch (Exception e) {
      fail("Exception should not be thrown when you are deleting from an empty list.");
    }

    score += 3;
  }

  @Test
  public void testNext() {
    try {
      addressBook.next();
    } catch (Exception e) {
      fail("No exception should have been thrown here");
    }

    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    assertEquals(contact1, addressBook.getCurrentContact());

    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact2);
    assertEquals(contact2, addressBook.getCurrentContact());

    Contact contact3 = new Contact("Jane", "Doe", "555-5555",
        "doe2@sbcc.edu");
    addressBook.addContact(contact3);
    assertEquals(contact3, addressBook.getCurrentContact());

    addressBook.next();
    assertEquals(contact1, addressBook.getCurrentContact());

    addressBook.next();
    assertEquals(contact2, addressBook.getCurrentContact());

    addressBook.next();
    assertEquals(contact3, addressBook.getCurrentContact());

    score += 3;
  }

  @Test
  public void testPrevious() {
    try {
      addressBook.previous();
    } catch (Exception e) {
      fail("No exception should have been thrown here");
    }

    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    assertEquals(contact1, addressBook.getCurrentContact());

    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact2);
    assertEquals(contact2, addressBook.getCurrentContact());

    Contact contact3 = new Contact("Jane", "Doe", "555-5555",
        "doe2@sbcc.edu");
    addressBook.addContact(contact3);
    assertEquals(contact3, addressBook.getCurrentContact());

    addressBook.previous();
    assertEquals(contact2, addressBook.getCurrentContact());

    addressBook.previous();
    assertEquals(contact1, addressBook.getCurrentContact());

    addressBook.previous();
    assertEquals(contact3, addressBook.getCurrentContact());

    score += 3;
  }

  @Test
  public void testIsEmpty() {
    assertEquals(true, addressBook.isEmpty());

    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);

    assertEquals(false, addressBook.isEmpty());

    score += 3;
  }

  @Test
  public void testUpdateContact() {
    try {
      addressBook.updateContact("Custom Field 1", "Value 1");
    } catch (Exception e) {
      fail("No Exception is thrown here.");
    }

    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    addressBook.updateContact("First Name", "Arnold");
    assertEquals("Arnold", contact1.getFirstName());
    addressBook.updateContact("Last Name", "Gowans Jr.");
    assertEquals("Gowans Jr.", contact1.getLastName());
    addressBook.updateContact("Phone Number", "555-5555");
    assertEquals("555-5555", contact1.getPhoneNumber());
    addressBook.updateContact("Email Address", "gowans@yahoo.com");
    assertEquals("gowans@yahoo.com", contact1.getEmailAddress());
    addressBook.updateContact("Custom Field 1", "Value 1");
    assertEquals("Value 1", contact1.getCustomFields()
        .get("Custom Field 1"));

    score += 5;
  }

  @Test
  public void testGetContactCount() {
    assertEquals(0, addressBook.getContactCount().intValue());

    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    assertEquals(1, addressBook.getContactCount().intValue());

    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact2);
    assertEquals(2, addressBook.getContactCount().intValue());

    score += 3;
  }

  @Test
  public void testGetCurrentContact() {
    try {
      Contact currentContact = addressBook.getCurrentContact();
      assertNull(currentContact);
    } catch (Exception e) {
      fail("Exception should not have been thrown here.");
    }

    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    addressBook.addContact(contact1);
    assertEquals(contact1, addressBook.getCurrentContact());

    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact2);
    assertEquals(contact2, addressBook.getCurrentContact());

    score += 3;
  }

  @Test
  public void testSearchForContact() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    contact1.getCustomFields().put("Custom Field 1", "Value 1");
    addressBook.addContact(contact1);

    Contact contact4 = new Contact("David", "Kloos", "555-5555",
        "doe@sbcc.edu");
    addressBook.addContact(contact4);

    ArrayList<Contact> contactsFound = addressBook
        .searchForContact("David");
    assertEquals(2, contactsFound.size());
    assertEquals(contact1, contactsFound.get(0));
    assertEquals(contact4, contactsFound.get(1));

    contactsFound = addressBook.searchForContact("Kloos");
    assertEquals(1, contactsFound.size());
    assertEquals(contact4, contactsFound.get(0));

    contactsFound = addressBook.searchForContact("Value");
    assertEquals(1, contactsFound.size());
    assertEquals(contact1, contactsFound.get(0));

    contactsFound = addressBook.searchForContact("911");
    assertEquals(1, contactsFound.size());
    assertEquals(contact1, contactsFound.get(0));

    contactsFound = addressBook.searchForContact("doe@sbcc.edu");
    assertEquals(1, contactsFound.size());
    assertEquals(contact4, contactsFound.get(0));

    score += 6;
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
      assertNotNull(
          "Your Hash Map for custom fields should not be null after Contact constructor is called.",
          contact1.getCustomFields());
    } catch (Exception e) {
      fail("Something is wrong with your default constructor in your Contact class.");
    }

    score += 3;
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
      assertNotNull(
          "Your Hash Map for custom fields should not be null after Contact constructor is called.",
          contact1.getCustomFields());
    } catch (Exception e) {
      fail("Something is wrong with your custom constructor in your Contact class.");
    }

    score += 3;
  }

  @Test
  public void testGetFirstName() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    assertEquals(
        "Something wrong in your custom constructor or first name getter.",
        "David", contact1.getFirstName());

    score += 3;
  }

  @Test
  public void testSetters() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    contact1.setEmailAddress("doe@sbcc.edu");
    assertEquals("doe@sbcc.edu", contact1.getEmailAddress());
    contact1.setFirstName("John");
    assertEquals("John", contact1.getFirstName());
    contact1.setLastName("Doe");
    assertEquals("Doe", contact1.getLastName());
    contact1.setPhoneNumber("555-5555");
    assertEquals("555-5555", contact1.getPhoneNumber());

    score += 3;
  }

  @Test
  public void testAddCustomField() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    contact1.getCustomFields().put("note", "remember to call John at 3");
    assertEquals(contact1AsString + "\nnote: remember to call John at 3",
        contact1.toString());

    score += 3;
  }

  @Test
  public void testToString() {
    Contact contact1 = new Contact("David", "Gowans", "911",
        "gowans@sbcc.edu");
    assertEquals(contact1AsString, contact1.toString());
    Contact contact2 = new Contact("John", "Doe", "555-5555",
        "doe@sbcc.edu");
    assertEquals(contact2AsString, contact2.toString());

    score += 3;
  }

  // ***** IGNORE ***** //
  @Before
  public void setUp() throws Exception {
    contact1AsString = "First Name: David\nLast Name: Gowans\nPhone Number: 911\nEmail Address: gowans@sbcc.edu";
    contact2AsString = "First Name: John\nLast Name: Doe\nPhone Number: 555-5555\nEmail Address: doe@sbcc.edu";
    addressBook = new AddressBook();
  }

  @After
  public void tearDown() throws Exception {
    addressBook = null;
  }

  @BeforeClass
  public static void setUpBeforeClass() throws Exception {
    score = 0;
  }

  @AfterClass
  public static void tearDownAfterClass() throws Exception {
    System.out.println("You got a score of " + score + "/50.");
    System.out
        .println("Points will be subtracted if you don't meet the following requirements:");
    System.out
        .println("1. Code is properly commented with javadocs and comments.");
    System.out
        .println("2. Variable names use camel case and are full words.");
    System.out
        .println("No points will be awarded if project does not run.");
  }

  private String contact1AsString;
  private String contact2AsString;
  private AddressBook addressBook;

  private static int score;
}
