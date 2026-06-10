// Student Number: 24805748
/**
 * Represents a customer object in the system Stores relevant contact
 * information used when placing orders
 */
public class PhoenixCustomer {

	private final int customerId;
	private String customerName;
	private String customerAddress;
	private String customerEmail;
	private String customerPhoneNumber;

	public PhoenixCustomer(int customerId, String customerName, String customerAddress, String customerEmail,
			String customerPhoneNumber) {

		this.customerId = customerId;
		this.customerName = customerName;
		this.customerAddress = customerAddress;
		this.customerEmail = customerEmail;
		this.customerPhoneNumber = customerPhoneNumber;
	}

	// Getters
	public int getCustomerId() {
		return customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public String getCustomerPhoneNumber() {
		return customerPhoneNumber;
	}

	// Setters
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public void setCustomerPhoneNumber(String customerPhoneNumber) {
		this.customerPhoneNumber = customerPhoneNumber;
	}

	// Output methods
	@Override
	public String toString() {
		return "ID             : " + customerId + "\n" + "Name           : " + customerName + "\n" + "Address        : "
				+ customerAddress + "\n" + "Email          : " + customerEmail + "\n" + "Phone number   : "
				+ customerPhoneNumber + "\n";
	}
}
