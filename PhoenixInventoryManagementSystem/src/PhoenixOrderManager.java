// Student Number: 24805748

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Manages order records in the system.
 *
 * Centralises order validation, stock handling and file handling. Coordinates
 * with customer and product managers to ensure orders remain consistent and
 * valid.
 *
 * Order ID generation is handled here to keep UI code simple and consistent.
 */
public class PhoenixOrderManager {

	private final ArrayList<PhoenixOrder> orders = new ArrayList<>();
	private int nextOrderId = 1;

	private final PhoenixCustomerManager customerManager;
	private final PhoenixProductManager productManager;

	// Constructor

	/**
	 * Creates a new order manager.
	 *
	 * @param productManager  manager used for product lookup and stock updates
	 * @param customerManager manager used for customer validation
	 */
	public PhoenixOrderManager(PhoenixProductManager productManager, PhoenixCustomerManager customerManager) {
		this.productManager = productManager;
		this.customerManager = customerManager;
	}

	// Public methods

	/**
	 * Generates the next available order ID.
	 *
	 * @return unique order ID
	 */
	public int generateOrderId() {
		return nextOrderId++;
	}

	/**
	 * Adds an order to the system.
	 *
	 * Reduces product stock if the order is valid.
	 *
	 * @param order order to be added
	 * @return true if the order was added successfully
	 */
	public boolean addOrder(PhoenixOrder order) {

		if (validateOrder(order) == false) {
			return false;
		}

		for (PhoenixProduct product : order.getProducts()) {
			PhoenixProduct storedProduct = productManager.findByProductName(product.getProductName());
			// Positive adjustment reduces stock as per adjustQuantity method in the
			// PhoenixProduct class
			storedProduct.adjustQuantity(1);
		}

		orders.add(order);
		return true;
	}

	/**
	 * Finds an order by ID.
	 *
	 * @param id order ID to search for
	 * @return matching order, or null if not found
	 */
	public PhoenixOrder findByOrderId(int id) {
		for (PhoenixOrder order : orders) {
			if (order.getOrderId() == id) {
				return order;
			}
		}
		return null;
	}

	/**
	 * Deletes an order by ID.
	 *
	 * Restores product stock when an order is removed.
	 *
	 * @param id order ID to delete
	 * @return true if deleted successfully
	 */
	public boolean deleteByOrderId(int id) {

		PhoenixOrder order = findByOrderId(id);

		if (order == null) {
			return false;
		}

		for (PhoenixProduct product : order.getProducts()) {
			PhoenixProduct storedProduct = productManager.findByProductName(product.getProductName());
			// Negative adjustment restores stock as per adjustQuantity method in the
			// PhoenixProduct class
			storedProduct.adjustQuantity(-1);
		}
		orders.remove(order);
		return true;
	}

	/**
	 * Returns a copy of all orders.
	 *
	 * @return list of orders
	 */
	public ArrayList<PhoenixOrder> getAllOrders() {
		return new ArrayList<>(orders);
	}

	// Edit methods

	/**
	 * Edits the products associated with an existing order.
	 *
	 * Restores original stock levels if validation fails.
	 *
	 * @param orderId     ID of the order to edit
	 * @param newProducts replacement product list
	 * @return true if the edit succeeds, false otherwise
	 */
	public boolean editOrder(int orderId, ArrayList<PhoenixProduct> newProducts) {

		PhoenixOrder existingOrder = findByOrderId(orderId);

		if (existingOrder == null) {
			return false;
		}

		// Restore stock from the existing order before applying changes
		for (PhoenixProduct product : existingOrder.getProducts()) {
			PhoenixProduct storedProduct = productManager.findByProductName(product.getProductName());
			storedProduct.adjustQuantity(-1);
		}

		// Use a temporary order to validate changes without affecting the original
		PhoenixOrder tempOrder = new PhoenixOrder(existingOrder.getOrderId(), existingOrder.getCustomer(),
				existingOrder.getOrderDate());

		tempOrder.getProducts().addAll(newProducts);

		if (validateOrder(tempOrder) == false) {

			// Validation failed, re-apply old stock
			for (PhoenixProduct product : existingOrder.getProducts()) {
				PhoenixProduct storedProduct = productManager.findByProductName(product.getProductName());
				storedProduct.adjustQuantity(1);
			}

			return false;
		}

		// Take stock for new products
		for (PhoenixProduct product : newProducts) {
			PhoenixProduct storedProduct = productManager.findByProductName(product.getProductName());
			storedProduct.adjustQuantity(1);
		}

		existingOrder.getProducts().clear();
		existingOrder.getProducts().addAll(newProducts);

		return true;
	}

	// File handling methods

	/**
	 * Saves all orders to file.
	 * 
	 * Orders are written in a structured format for loading.
	 * 
	 * @throws IOException if the file cannot be written
	 */
	public void saveOrders() throws IOException {

		try (FileWriter writer = new FileWriter("orders.txt")) {

			for (PhoenixOrder order : orders) {

				writer.write(order.getOrderId() + "\n");
				writer.write(order.getCustomer().getCustomerId() + "\n");

				ArrayList<PhoenixProduct> products = order.getProducts();
				writer.write(products.size() + "\n");

				for (PhoenixProduct product : products) {
					writer.write(product.getProductName() + "\n");
				}

				writer.write(order.getOrderDate() + "\n");
			}

		}
	}

	/**
	 * Loads orders from file.
	 *
	 * Loads previously saved order objects and updates the next available order ID.
	 *
	 * @throws IOException if the file cannot be read.
	 */
	public void loadOrders() throws IOException {

		int biggestId = 0;

		try (Scanner scanner = new Scanner(new FileReader("orders.txt"))) {

			orders.clear();

			while (scanner.hasNextLine()) {

				int orderId = Integer.parseInt(scanner.nextLine().trim());
				if (orderId > biggestId) {
					biggestId = orderId;
				}

				int customerId = Integer.parseInt(scanner.nextLine().trim());
				PhoenixCustomer customer = customerManager.findByCustomerId(customerId);

				int productCount = Integer.parseInt(scanner.nextLine().trim());
				ArrayList<PhoenixProduct> products = new ArrayList<>();

				for (int i = 0; i < productCount; i++) {
					String productName = scanner.nextLine();
					PhoenixProduct product = productManager.findByProductName(productName);
					if (product != null) {
						products.add(product);
					}
				}

				LocalDate orderDate = LocalDate.parse(scanner.nextLine());

				PhoenixOrder order = new PhoenixOrder(orderId, customer, orderDate);
				order.getProducts().addAll(products);

				orders.add(order);
			}

			nextOrderId = biggestId + 1;

		} catch (FileNotFoundException exceptionOnLoad) {
			// File not found. No orders loaded.
		} catch (Exception exceptionOnLoad) {
			throw new IOException("Error reading order file", exceptionOnLoad);
		}
	}

	// Validation methods

	/**
	 * Runs all validation checks required for an order.
	 *
	 * @param order order to validate
	 * @return true if the order passes all validation checks
	 */
	private boolean validateOrder(PhoenixOrder order) {

		if (order == null) {
			return false;
		}

		if (customerExists(order) == false) {
			return false;
		}

		if (containsProducts(order) == false) {
			return false;
		}

		if (productsInStock(order) == false) {
			return false;
		}

		return true;
	}

	/**
	 * Checks whether the order customer exists in the system.
	 *
	 * @param order order to validate
	 * @return true if the customer exists
	 */
	private boolean customerExists(PhoenixOrder order) {

		if (order.getCustomer() == null) {
			return false;
		}

		return customerManager.findByCustomerId(order.getCustomer().getCustomerId()) != null;
	}

	/**
	 * Checks whether the order contains at least one product.
	 *
	 * @param order order to validate
	 * @return true if the order has products
	 */
	private boolean containsProducts(PhoenixOrder order) {
		return order.getProducts().isEmpty() == false;
	}

	/**
	 * Checks whether all products in the order exist and have stock available.
	 *
	 * @param order order to validate
	 * @return true if all ordered products exist and have stock
	 */
	private boolean productsInStock(PhoenixOrder order) {

		for (PhoenixProduct product : order.getProducts()) {

			PhoenixProduct storedProduct = productManager.findByProductName(product.getProductName());

			if (storedProduct == null) {
				return false;
			}

			if (storedProduct.getQuantity() <= 0) {
				return false;
			}
		}

		return true;
	}
}
