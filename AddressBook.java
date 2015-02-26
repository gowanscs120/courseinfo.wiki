package edu.sbcc.hw5;

import java.util.ArrayList;

/**
 * A model of an address book which keeps track of contacts. An address book
 * object should keep track of the concept of a current contact (think index).
 * You must use an ArrayList for your implementation.
 */
public class AddressBook {

	/**
	 * Default constructor for an address book. You should initialize your
	 * objects here.
	 */
	public AddressBook() {

	}

	/**
	 * Add a contact by passing in a constructed contact object filled with
	 * data. The current contact should be updated to refer to the index of the
	 * newly added contact. It will just add the contact at end of the list.
	 * 
	 * @param contact
	 *            the contact object to add to the address book.
	 */
	public void addContact(Contact contact) {

	}

	/**
	 * Remove a contact by deleting what ever index the current contact refers
	 * to. The current contact index should be updated to point at the next
	 * contact in the list. If you are deleting the contact at the end of the
	 * list you should update the current contact index to refer to the first
	 * contact in the list.
	 */
	public void deleteContact() {

	}

	/**
	 * Update the current contact index to refer to the next contact in the
	 * list. If you are at the last item in the list then you should update the
	 * current contact index to point at the first contact in the list.
	 */
	public void next() {

	}

	/**
	 * Update the current contact index to refer to the previous contact in the
	 * list. If you are at the first item in the list then you should update the
	 * current contact index to point at the last contact in the list.
	 */
	public void previous() {

	}

	/**
	 * Check if the address book has any contacts in it or not.
	 * 
	 * @return true if there are no contacts in the address book, otherwise
	 *         false
	 */
	public Boolean isEmpty() {
		return null;
	}

	/**
	 * Update a single field of the current contact. This can also be used to
	 * update a contact with a new custom field.
	 * 
	 * @param fieldName
	 *            the name of the field to update
	 * @param fieldValue
	 *            the value of the field to update to
	 */
	public void updateContact(String fieldName, String fieldValue) {

	}

	/**
	 * Get the current number of contacts in the address book.
	 * 
	 * @return the count as an integer of the number of contacts in the address
	 *         book
	 */
	public Integer getContactCount() {
		return null;
	}

	/**
	 * Get the contact object that the current contact index refers to
	 * 
	 * @return the current contact object
	 */
	public Contact getCurrentContact() {
		return null;
	}

	/**
	 * Search for a string value within a contact. If the provided value exists
	 * anywhere within a contact, it should be considered a match. If multiple
	 * contacts are found to have a match then both should be returned.
	 * 
	 * @param valueToSearchFor
	 *            the string value to search for in a contact
	 * @return a list of contacts that contain the string value provided
	 */
	public ArrayList<Contact> searchForContact(String valueToSearchFor) {
		return null;
	}

	private ArrayList<Contact> contacts;
	private Integer currentContactIndex;
}
