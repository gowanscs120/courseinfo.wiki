package edu.sbcc.hw7;

/**
 * Models an abstract dessert item with a name. You MUST NOT edit the provided
 * constructor, methods, and instance variable. You may however add methods and
 * implement interfaces if you so choose.
 * 
 * @author Arnold David Gowans Jr.
 *
 */
public abstract class DessertItem {

	/**
	 * The only constructor for a dessert item that take the name of the dessert
	 * as an argument. It will truncate the name of the dessert if its length is
	 * greater than the max item name size allowed.
	 * 
	 * @param name
	 *            the name of the dessert item
	 */
	public DessertItem(String name) {
		if (name.length() <= DessertShoppe.MAX_ITEM_NAME_SIZE) {
			this.name = name;
		} else {
			this.name = name.substring(0, DessertShoppe.MAX_ITEM_NAME_SIZE);
		}
	}

	/**
	 * Returns the name of the dessert item.
	 * 
	 * @return the name of the dessert item.
	 */
	public final String getName() {
		return name;
	}

	/**
	 * Returns the cost of a dessert item.
	 * 
	 * @return the cost of a dessert item.
	 */
	public abstract int getCost();

	private String name;

}
