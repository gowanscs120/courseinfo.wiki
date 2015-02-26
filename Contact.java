package edu.sbcc.hw5;

import java.util.HashMap;

/**
 * Models a Contact with a first name, last name, phone number, email address,
 * and any variable number of custom fields.
 */
public class Contact {

	/**
	 * Default constructor used for testing. This must be inserted here since we
	 * have a custom constructor and java no longer creates a default
	 * constructor when you have a custom constructor. You must initialize your
	 * objects here.
	 */
	public Contact() {
	}

	/**
	 * Custom constructor that builds a contact with the specified values. Does
	 * not include custom fields. You must initialize your objects here.
	 * 
	 * @param firstName
	 *            the first name of the contact
	 * @param lastName
	 *            the last name of the contact
	 * @param phoneNumber
	 *            the phone number of the contact
	 * @param emailAddress
	 *            the email address of the contact
	 */
	public Contact(String firstName, String lastName, String phoneNumber,
			String emailAddress) {
	}

	/**
	 * Getter for the first name of this contact. Allows the AddressBook
	 * developer to get the value of the first name of a contact.
	 * 
	 * @return the first name of the contact as a string
	 */
	public String getFirstName() {
		return null;
	}

	/**
	 * Setter for the first name of this contact. Allows the AddressBook
	 * developer to set the value of the first name of a contact.
	 * 
	 * @param firstName
	 *            the first name as a string to set to
	 */
	public void setFirstName(String firstName) {

	}

	/**
	 * Getter for the last name of this contact. Allows the AddressBook
	 * developer to get the value of the last name of a contact.
	 * 
	 * @return the last name of the contact as a string
	 */
	public String getLastName() {
		return null;
	}

	/**
	 * Setter for the last name of this contact. Allows the AddressBook
	 * developer to set the value of the last name of a contact.
	 * 
	 * @param lastName
	 *            the last name as a string to set to
	 */
	public void setLastName(String lastName) {

	}

	/**
	 * Getter for the phone number of this contact. Allows the AddressBook
	 * developer to get the value of the phone number of a contact.
	 * 
	 * @return the phone number of the contact as a string
	 */
	public String getPhoneNumber() {
		return null;
	}

	/**
	 * Setter for the phone number of this contact. Allows the AddressBook
	 * developer to set the value of the phone number of a contact.
	 * 
	 * @param phoneNumber
	 *            the phone number as a string to set to
	 */
	public void setPhoneNumber(String phoneNumber) {

	}

	/**
	 * Getter for the email of this contact. Allows the AddressBook developer to
	 * get the value of the email of a contact.
	 * 
	 * @return the email of the contact as a string
	 */
	public String getEmailAddress() {
		return null;
	}

	/**
	 * Setter for the email of this contact. Allows the AddressBook developer to
	 * set the value of the email of a contact.
	 * 
	 * @param emailAddress
	 *            the email as a string to set to
	 */
	public void setEmailAddress(String emailAddress) {

	}

	/**
	 * Get a representation of the custom fields of this contact.
	 * 
	 * @return a Map representation of custom fields with name of the field as
	 *         the "key" and the value of the field as the "value"
	 */
	public HashMap<String, String> getCustomFields() {
		return null;
	}

	/**
	 * Adds a custom field to a contact with a specified value. Can be used to
	 * update an existing field to a new value.
	 * 
	 * @param fieldName
	 *            the name of the field to create or update
	 * @param fieldValue
	 *            the value of to set this custom field to, will overwrite a
	 *            preexisting value if field already exists
	 */
	public void addCustomField(String fieldName, String fieldValue) {

	}

	/**
	 * Provides a string representation of a contact. Use your string parsing
	 * knowledge to make the string look like what's required by the contact
	 * tests.
	 * 
	 * @return a string representation of a contact
	 */
	public String toString() {
		return null;
	}

}
