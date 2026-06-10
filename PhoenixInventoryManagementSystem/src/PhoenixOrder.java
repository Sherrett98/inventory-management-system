// Student Number: 24805748
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Represents an order placed by a customer Stores the ordered products and the
 * date of the order
 */
public class PhoenixOrder {

	private final int orderId;
	private PhoenixCustomer customer;
	private ArrayList<PhoenixProduct> products;
	private LocalDate orderDate;

	public PhoenixOrder(int orderId, PhoenixCustomer customer) {

		this.orderId = orderId;
		this.customer = customer;
		this.products = new ArrayList<>();
		this.orderDate = LocalDate.now();
	}

	public PhoenixOrder(int orderId, PhoenixCustomer customer, LocalDate orderDate) {

		this.orderId = orderId;
		this.customer = customer;
		this.products = new ArrayList<>();
		this.orderDate = orderDate;
	}

	// Getters
	public int getOrderId() {
		return orderId;
	}

	public PhoenixCustomer getCustomer() {
		return customer;
	}

	public ArrayList<PhoenixProduct> getProducts() {
		return products;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	// Output methods
	@Override
	public String toString() {
		String result = "Order details\n\n" + "Order ID       : " + orderId + "\n" + "Customer ID    : "
				+ customer.getCustomerId() + "\n" + "Customer name  : " + customer.getCustomerName() + "\n"
				+ "Order date     : " + orderDate + "\n\n" + "Product details\n\n";

		for (PhoenixProduct product : products) {
			result += product.toString() + "\n\n";
		}
		return result;
	}
}