// Student Number: 24805748

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Manages customer records in the system.
 *
 * Centralises customer validation, editing, and file handling.
 *
 * Automatic ID generation is handled here to keep UI code simple and
 * consistent.
 */
public class PhoenixCustomerManager {

	private final ArrayList<PhoenixCustomer> customers = new ArrayList<>();
	private int nextCustomerId = 1;

	// Public methods

	/**
	 * Adds a new customer to the system.
	 *
	 * Automatically generates a customer ID and validates customer details before
	 * storing.
	 *
	 * @param customerName        customer name
	 * @param customerAddress     customer address
	 * @param customerEmail       customer email address
	 * @param customerPhoneNumber customer phone number (optional)
	 * @return true if the customer was added successfully, false if validation
	 *         fails
	 */
	public boolean addCustomer(String customerName, String customerAddress, String customerEmail,
			String customerPhoneNumber) {

		int customerId = nextCustomerId++;

		PhoenixCustomer customer = new PhoenixCustomer(customerId, customerName, customerAddress, customerEmail,
				customerPhoneNumber);

		if (validateCustomer(customer) == false) {
			return false;
		}

		customers.add(customer);
		return true;
	}

	/**
	 * Finds a customer by customer ID.
	 *
	 * @param id customer ID to search for
	 * @return matching customer, or null if not found
	 */
	public PhoenixCustomer findByCustomerId(int id) {
		for (PhoenixCustomer customer : customers) {
			if (customer.getCustomerId() == id) {
				return customer;
			}
		}
		return null;
	}

	/**
	 * Deletes a customer by customer ID.
	 *
	 * @param id customer ID to delete
	 * @return true if deleted successfully, false if not found
	 */
	public boolean deleteByCustomerId(int id) {

		PhoenixCustomer customer = findByCustomerId(id);

		if (customer == null) {
			return false;
		}

		customers.remove(customer);
		return true;
	}

	/**
	 * Returns a copy of the customer list to preserve encapsulation.
	 *
	 * @return copy of all customers
	 */
	public ArrayList<PhoenixCustomer> getAllCustomers() {
		return new ArrayList<>(customers);
	}

	// Edit methods

	/**
	 * Edits an existing customer's details.
	 *
	 * Restores original values if validation fails.
	 *
	 * @param customerId             customer ID to edit
	 * @param newCustomerName        new customer name
	 * @param newCustomerAddress     new customer address
	 * @param newCustomerEmail       new customer email
	 * @param newCustomerPhoneNumber new customer phone number (optional)
	 * @return true if edit succeeds, false if customer not found or validation
	 *         fails
	 */
	public boolean editCustomer(int customerId, String newCustomerName, String newCustomerAddress,
			String newCustomerEmail, String newCustomerPhoneNumber) {

		PhoenixCustomer customer = findByCustomerId(customerId);

		if (customer == null) {
			return false;
		}

		// Store original values so changes can be safely reverted if validation fails
		String oldName = customer.getCustomerName();
		String oldAddress = customer.getCustomerAddress();
		String oldEmail = customer.getCustomerEmail();
		String oldPhone = customer.getCustomerPhoneNumber();

		customer.setCustomerName(newCustomerName);
		customer.setCustomerAddress(newCustomerAddress);
		customer.setCustomerEmail(newCustomerEmail);
		customer.setCustomerPhoneNumber(newCustomerPhoneNumber);

		if (validateCustomer(customer) == false) {

			customer.setCustomerName(oldName);
			customer.setCustomerAddress(oldAddress);
			customer.setCustomerEmail(oldEmail);
			customer.setCustomerPhoneNumber(oldPhone);
			return false;
		}

		return true;
	}

	// File handling methods

	/**
	 * Saves all customers to file.
	 *
	 * Customers are written in a structured format for loading.
	 *
	 * @throws IOException if the file cannot be written
	 */

	public void saveCustomers() throws IOException {

		try (FileWriter writer = new FileWriter("customers.txt")) {

			for (PhoenixCustomer customer : customers) {
				writer.write(customer.getCustomerId() + "\n");
				writer.write(customer.getCustomerName() + "\n");
				writer.write(customer.getCustomerAddress() + "\n");
				writer.write(customer.getCustomerEmail() + "\n");
				writer.write(customer.getCustomerPhoneNumber() + "\n");
			}

		}
	}

	/**
	 * Loads customers from file.
	 *
	 * Loads previously saved customer objects and updates the next available
	 * customer ID.
	 *
	 * @throws IOException if the file cannot be read or parsed
	 */
	public void loadCustomers() throws IOException {

		int biggestId = 0;

		try (Scanner scanner = new Scanner(new FileReader("customers.txt"))) {

			// Clear list to avoid duplicate customers when loading
			customers.clear();

			while (scanner.hasNextLine()) {

				int customerId = Integer.parseInt(scanner.nextLine().trim());

				if (customerId > biggestId) {
					biggestId = customerId;
				}

				String customerName = scanner.nextLine();
				String customerAddress = scanner.nextLine();
				String customerEmail = scanner.nextLine();
				String customerPhoneNumber = scanner.nextLine();

				PhoenixCustomer customer = new PhoenixCustomer(customerId, customerName, customerAddress, customerEmail,
						customerPhoneNumber);

				customers.add(customer);
			}

			nextCustomerId = biggestId + 1;

		} catch (FileNotFoundException exceptionOnLoad) {

			// File not found. No customers loaded.

		} catch (Exception exceptionOnLoad) {
			throw new IOException("Error reading customer file", exceptionOnLoad);
		}
	}

	// Validation methods

	/**
	 * Runs all validation checks required for a customer.
	 *
	 * @param customer customer to validate
	 * @return true if the customer passes all validation checks
	 */
	private boolean validateCustomer(PhoenixCustomer customer) {

		if (customer == null) {
			return false;
		}

		if (validateCustomerName(customer) == false) {
			return false;
		}

		if (validateCustomerAddress(customer) == false) {
			return false;
		}

		if (validateCustomerEmail(customer) == false) {
			return false;
		}

		if (validateCustomerPhoneNumber(customer) == false) {
			return false;
		}

		return true;
	}

	private boolean validateCustomerName(PhoenixCustomer customer) {

		if (customer.getCustomerName() == null) {
			return false;
		}

		String trimmedName = customer.getCustomerName().trim();

		if (trimmedName.length() < 2) {
			return false;
		}

		return true;
	}

	private boolean validateCustomerAddress(PhoenixCustomer customer) {

		if (customer.getCustomerAddress() == null) {
			return false;
		}

		String trimmedAddress = customer.getCustomerAddress().trim();

		if (trimmedAddress.length() < 7) {
			return false;
		}

		return true;
	}

	/**
	 * Validates a customer's email address.
	 *
	 * Checks that an '@' exists and that there is text on both sides.
	 */
	private boolean validateCustomerEmail(PhoenixCustomer customer) {

		if (customer.getCustomerEmail() == null) {
			return false;
		}

		String trimmedEmail = customer.getCustomerEmail().trim();

		if (trimmedEmail.length() == 0) {
			return false;
		}

		int checkAt = trimmedEmail.indexOf("@");

		if (checkAt == -1) {
			return false;
		}
		if (checkAt == 0) {
			return false;
		}
		if (checkAt == trimmedEmail.length() - 1) {
			return false;
		}

		return true;
	}

	/**
	 * Validates a customer's phone number.
	 *
	 * Optional field: valid if null or blank. If provided, must be at least 10
	 * characters.
	 */
	private boolean validateCustomerPhoneNumber(PhoenixCustomer customer) {

		if (customer.getCustomerPhoneNumber() == null) {
			return true;
		}

		String trimmedNumber = customer.getCustomerPhoneNumber().trim();

		if (trimmedNumber.length() == 0) {
			return true;
		}
		if (trimmedNumber.length() < 10) {
			return false;
		}

		return true;
	}
}
