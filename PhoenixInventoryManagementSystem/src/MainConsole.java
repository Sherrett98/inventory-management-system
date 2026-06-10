
// Student Number: 24805748
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Entry point for the Phoenix Inventory System.
 *
 * Provides an interface for managing products, customers and orders. This class
 * is responsible for user interaction only and outsources logic to the relevant
 * manager classes.
 */
public class MainConsole {

	/**
	 * Runs the Phoenix Inventory System console menu.
	 *
	 * Loads data, displays the main menu, and processes user choices until the user
	 * exits. All validation and data handling is delegated to the manager classes.
	 */
	public static void main(String[] args) {

		// ========================================================================================
		// Startup and main menu
		// ========================================================================================

		PhoenixProductManager productManager = new PhoenixProductManager();
		PhoenixCustomerManager customerManager = new PhoenixCustomerManager();
		PhoenixOrderManager orderManager = new PhoenixOrderManager(productManager, customerManager);

		try {
			productManager.loadProducts();
			System.out.println(productManager.getAllProducts().size() + " Products loaded");
		} catch (Exception exceptionOnLoad) {
			System.out.println(exceptionOnLoad.getMessage());
		}
		try {
			customerManager.loadCustomers();
			System.out.println();
			System.out.println(customerManager.getAllCustomers().size() + " customers loaded");
		} catch (Exception exceptionOnLoad) {
			System.out.println(exceptionOnLoad.getMessage());
		}
		try {
			orderManager.loadOrders();
			System.out.println();
			System.out.println(orderManager.getAllOrders().size() + " orders loaded\n");
		} catch (Exception exceptionOnLoad) {
			System.out.println(exceptionOnLoad.getMessage());
		}

		Scanner scanner = new Scanner(System.in);

		// Main menu that displays products, customers and order submenu options

		printHeader();

		while (true) {

			printMainMenu();

			int mainChoice = stringErrorHandlingInt(scanner, "\nChoose an option: ");

			switch (mainChoice) {
			case 1:
				productMenu(productManager, scanner);
				break;
			case 2:
				customerMenu(customerManager, scanner);
				break;
			case 3:
				orderMenu(orderManager, customerManager, productManager, scanner);
				break;
			case 4:
				try {
					productManager.saveProducts();
					System.out.println();
					System.out.println("Products saved successfully");
				} catch (IOException exceptionOnSave) {
					System.out.println("Error saving products file");
				}
				try {
					customerManager.saveCustomers();
					System.out.println();
					System.out.println("Customers saved successfully");
				} catch (Exception exceptionOnSave) {
					System.out.println("Error saving customers file");
				}
				try {
					orderManager.saveOrders();
					System.out.println();
					System.out.println("Orders saved successfully");
				} catch (Exception exceptionOnSave) {
					System.out.println("Error saving orders file");
				}
				System.out.println("\nSystem going dark\n");
				return;
			default:
				System.out.println("Invalid option\n");
			}
		}
	}

	/**
	 * Prints the system header banner.
	 */
	private static void printHeader() {
		
		System.out.println(" ==========================");
		System.out.println("  Phoenix Inventory System");
		System.out.println(" ==========================\n");
	}

	private static void printMainMenu() {
		
		System.out.println("1. Products");
		System.out.println("2. Customers");
		System.out.println("3. Orders");
		System.out.println("4. Save and Exit");
	}

	/**
	 * Displays the product menu
	 */
	private static void productMenu(PhoenixProductManager productManager, Scanner scanner) {

		while (true) {

			printProductMenu();
			
			int menuChoice = stringErrorHandlingInt(scanner, "Choose an option: ");

			switch (menuChoice) {
			case 1:
				addProduct(productManager, scanner);
				break;
			case 2:
				viewProduct(productManager, scanner);
				break;
			case 3:
				viewAllProducts(productManager);
				break;
			case 4:
				editProduct(productManager, scanner);
				break;
			case 5:
				deleteProduct(productManager, scanner);
				break;
			case 6:
				productManager.sortProductsByName();
				System.out.println("\nProducts sorted by name.\n");
				viewAllProducts(productManager);
				break;
			case 7:
				productManager.sortProductsByQuantity();
				System.out.println("\nProducts sorted by stock level.\n");
				viewAllProducts(productManager);
				break;
			case 8:
				productManager.sortProductsByProfitMargin();
				System.out.println("\nProducts sorted by profit margin.\n");
				viewAllProducts(productManager);
				break;
			case 9:
				viewProductsByType(productManager, scanner);
				break;
			case 10:
				try {
					productManager.saveProducts();
					System.out.println();
					System.out.println("Products saved successfully. Returning to main menu\n");
				} catch (IOException exceptionOnSave) {
					System.out.println("Error saving products file");
				}
				return;

			default:
				System.out.println("Invalid option\n");
			}
		}
	}

	/**
	 * Displays the customer menu
	 */
	private static void customerMenu(PhoenixCustomerManager customerManager, Scanner scanner) {

		while (true) {

			printCustomerMenu();
			
			System.out.println();
			int menuChoice = stringErrorHandlingInt(scanner, "Choose an option: ");

			switch (menuChoice) {
			case 1:
				addCustomer(customerManager, scanner);
				break;
			case 2:
				viewCustomer(customerManager, scanner);
				break;
			case 3:
				viewAllCustomers(customerManager);
				break;
			case 4:
				editCustomer(customerManager, scanner);
				break;
			case 5:
				deleteCustomer(customerManager, scanner);
				break;
			case 6:
				try {
					customerManager.saveCustomers();
					System.out.println();
					System.out.println("Customers saved successfully. Returning to main menu\n");
				} catch (Exception exceptionOnSave) {
					System.out.println("Error saving customers file");
				}
				return;
			default:
				System.out.println("Invalid option\n");
			}
		}
	}

	/**
	 * Displays the order menu
	 */
	private static void orderMenu(PhoenixOrderManager orderManager, PhoenixCustomerManager customerManager,
			PhoenixProductManager productManager, Scanner scanner) {

		while (true) {

			printOrderMenu();
			
			System.out.println();
			int menuChoice = stringErrorHandlingInt(scanner, "Choose an option: ");

			switch (menuChoice) {
			case 1:
				addOrder(orderManager, customerManager, productManager, scanner);
				break;
			case 2:
				viewOrder(orderManager, scanner);
				break;
			case 3:
				viewAllOrders(orderManager);
				break;
			case 4:
				editOrder(orderManager, scanner);
				break;
			case 5:
				deleteOrder(orderManager, scanner);
				break;
			case 6:
				try {
					orderManager.saveOrders();
					System.out.println();
					System.out.println("Orders saved successfully. Returning to main menu\n");
				} catch (Exception exceptionOnSave) {
					System.out.println("Error saving orders file");
				}
				return;
			default:
				System.out.println("Invalid option\n");
			}
		}
	}

	private static void printProductMenu() {
		
		System.out.println();
		System.out.println(" 1. Add product");
		System.out.println(" 2. View product");
		System.out.println(" 3. View all products");
		System.out.println(" 4. Edit product");
		System.out.println(" 5. Delete product");
		System.out.println(" 6. View products by name (A-Z)");
		System.out.println(" 7. View products by stock level (low to high)");
		System.out.println(" 8. View products by profit margin (high to low)");
		System.out.println(" 9. View products by type");
		System.out.println("10. Save and return to main menu\n");
	}

	private static void printCustomerMenu() {
		
		System.out.println();
		System.out.println("1. Add a new customer");
		System.out.println("2. View an existing customer");
		System.out.println("3. View all customers");
		System.out.println("4. Edit customer details");
		System.out.println("5. Delete customer");
		System.out.println("6. Save and return to main menu");
	}

	private static void printOrderMenu() {
		
		System.out.println();
		System.out.println("1. Add a new order");
		System.out.println("2. View an existing order");
		System.out.println("3. View all orders");
		System.out.println("4. Edit order details");
		System.out.println("5. Delete order");
		System.out.println("6. Save and return to main menu");
	}

	// ========================================================================================
	// Product add, view, view all, edit, delete and search by type
	// ========================================================================================

	/**
	 * Collects product details from the user and adds the product to the system.
	 *
	 * @param productManager manager used to store and validate products
	 * @param scanner        scanner used for user input
	 */
	private static void addProduct(PhoenixProductManager productManager, Scanner scanner) {
		
		System.out.println();
		System.out.println("1. Base");
		System.out.println("2. Trainer");
		System.out.println("3. Electrical");
		System.out.println("4. Collectible\n");

		int typeChoice = stringErrorHandlingInt(scanner, "Choose product type:: ");

		if (typeChoice > 4 || typeChoice < 1) {

			System.out.println("Invalid product type");
			return;
		}

		System.out.print("Enter product name: ");
		String name = scanner.nextLine();

		double buyPrice = stringErrorHandlingDouble(scanner, "Enter buy price: ");

		double sellPrice = stringErrorHandlingDouble(scanner, "Enter sell price: ");

		int quantity = stringErrorHandlingInt(scanner, "Enter quantity: ");

		System.out.print("Enter product category: ");
		String category = scanner.nextLine();

		System.out.print("Enter product condition: ");
		String condition = scanner.nextLine();

		PhoenixProduct productToAdd;

		// Create correct subclass based on the chosen type
		if (typeChoice == 2) {

			System.out.print("Enter brand: ");
			String brand = scanner.nextLine();

			System.out.print("Enter model: ");
			String model = scanner.nextLine();

			System.out.print("Enter colour: ");
			String colour = scanner.nextLine();

			System.out.print("Enter size: ");
			String size = scanner.nextLine();

			int yearReleased = stringErrorHandlingInt(scanner, "Enter year released: ");

			boolean boxIncluded = stringErrorHandlingYesNo(scanner, "Box included? (Yes/No): ");

			boolean deadstock = stringErrorHandlingYesNo(scanner, "Deadstock? (Yes/No): ");

			productToAdd = new TrainerProduct(0, name, buyPrice, sellPrice, quantity, category, condition, brand, model,
					colour, size, yearReleased, boxIncluded, deadstock);

		} else if (typeChoice == 3) {
			System.out.print("Enter brand: ");
			String brand = scanner.nextLine();

			System.out.print("Enter model: ");
			String model = scanner.nextLine();

			System.out.print("Enter serial number: ");
			String serialNumber = scanner.nextLine();

			int warrantyMonths = stringErrorHandlingInt(scanner, "Enter warranty months: ");

			int storageGb = stringErrorHandlingInt(scanner, "Enter storage (GB): ");
			System.out.print("Enter notes: ");
			String notes = scanner.nextLine();

			productToAdd = new ElectricalProduct(0, name, buyPrice, sellPrice, quantity, category, condition, brand,
					model, serialNumber, warrantyMonths, storageGb, notes);

		} else if (typeChoice == 4) {

			System.out.print("Enter edition: ");
			String edition = scanner.nextLine();

			int editionSize = stringErrorHandlingInt(scanner, "Enter edition size: ");

			int releaseYear = stringErrorHandlingInt(scanner, "Enter release year: ");

			boolean authenticated = stringErrorHandlingYesNo(scanner, "Authenticated? (Yes/No): ");

			boolean boxed = stringErrorHandlingYesNo(scanner, "Boxed? (Yes/No): ");

			System.out.print("Enter notes: ");
			String notes = scanner.nextLine();

			productToAdd = new CollectibleProduct(0, name, buyPrice, sellPrice, quantity, category, condition, edition,
					editionSize, releaseYear, authenticated, boxed, notes);

		} else {
			productToAdd = new PhoenixProduct(0, name, buyPrice, sellPrice, quantity, category, condition);

		}
		boolean added = productManager.addProduct(productToAdd);

		System.out.println();
		if (added) {
			System.out.println(productToAdd.getProductName() + " added successfully.\n");
		} else {
			System.out.println("Product not added. Invalid data.\n");

		}
	}

	/**
	 * Searches for and displays a single product by name.
	 *
	 * @param productManager manager used for product lookup
	 * @param scanner        scanner used for user input
	 */
	private static void viewProduct(PhoenixProductManager productManager, Scanner scanner) {

		System.out.println();
		System.out.print("Enter product name: ");
		String searchProductToView = scanner.nextLine();

		PhoenixProduct productToSearch = productManager.findByProductName(searchProductToView);

		if (productToSearch != null) {
			System.out.println();
			System.out.println(productToSearch);
		} else {
			System.out.println("\nNo product found\n");
		}
	}

	/**
	 * Displays all products currently stored in the system.
	 *
	 * @param productManager manager used to fetch stored products
	 */
	private static void viewAllProducts(PhoenixProductManager productManager) {

		ArrayList<PhoenixProduct> viewAllProducts = productManager.getAllProducts();

		if (viewAllProducts.isEmpty()) {
			System.out.println("No products found");
		} else {
			System.out.println();
			for (PhoenixProduct product : viewAllProducts) {
				System.out.println(product);
			}
		}
	}

	/**
	 * Allows the user to edit a product by searching for it by name and then
	 * updating its fields based on product type.
	 *
	 * @param productManager manager used for product lookup and updates
	 * @param scanner        scanner used for user input
	 */
	private static void editProduct(PhoenixProductManager productManager, Scanner scanner) {

		System.out.print("\nEnter product name: ");
		String searchName = scanner.nextLine();

		PhoenixProduct product = productManager.findByProductName(searchName);

		if (product == null) {
			System.out.print("\nNo product found\n");
			return;
		}

		System.out.println(product);
		System.out.println();

		// Base fields
		System.out.println();
		System.out.print("Enter new product name: ");
		String newName = scanner.nextLine();

		double newBuyPrice = stringErrorHandlingDouble(scanner, "Enter new buy price: ");

		double newSellPrice = stringErrorHandlingDouble(scanner, "Enter new sell price: ");

		int newQuantity = stringErrorHandlingInt(scanner, "Enter new quantity: ");

		System.out.print("Enter new category: ");
		String newCategory = scanner.nextLine();

		System.out.print("Enter new condition: ");
		String newCondition = scanner.nextLine();

		boolean editSuccessful;

		// Edit additional fields depending on the product subclass
		if (product instanceof TrainerProduct) {

			System.out.print("Enter new brand: ");
			String newBrand = scanner.nextLine();

			System.out.print("Enter new model: ");
			String newModel = scanner.nextLine();

			System.out.print("Enter new colour: ");
			String newColour = scanner.nextLine();

			System.out.print("Enter new size: ");
			String newSize = scanner.nextLine();

			boolean newBoxIncluded = stringErrorHandlingYesNo(scanner, "Box included?: (Yes/No) ");

			editSuccessful = productManager.editTrainerProduct(searchName, newName, newBuyPrice, newSellPrice,
					newQuantity, newCategory, newCondition, newBrand, newModel, newColour, newSize, newBoxIncluded);

		} else if (product instanceof ElectricalProduct) {

			System.out.print("Enter new brand: ");
			String newBrand = scanner.nextLine();

			System.out.print("Enter new model: ");
			String newModel = scanner.nextLine();

			int newStorageGb = stringErrorHandlingInt(scanner, "Enter new storage (GB): ");

			System.out.print("Enter notes: ");
			String newNotes = scanner.nextLine();

			editSuccessful = productManager.editElectricalProduct(searchName, newName, newBuyPrice, newSellPrice,
					newQuantity, newCategory, newCondition, newBrand, newModel, newStorageGb, newNotes);

		} else if (product instanceof CollectibleProduct) {

			boolean newAuthenticated = stringErrorHandlingYesNo(scanner, "Authenticated? (Yes/No): ");

			boolean newBoxed = stringErrorHandlingYesNo(scanner, "Boxed? (Yes/No): ");

			System.out.print("Enter notes: ");
			String newNotes = scanner.nextLine();

			editSuccessful = productManager.editCollectibleProduct(searchName, newName, newBuyPrice, newSellPrice,
					newQuantity, newCategory, newCondition, newAuthenticated, newBoxed, newNotes);

		} else {
			editSuccessful = productManager.editProductBaseFields(searchName, newName, newBuyPrice, newSellPrice,
					newQuantity, newCategory, newCondition);
		}

		if (editSuccessful) {
			System.out.println("\nProduct updated successfully.\n");
		} else {
			System.out.println("\nProduct not updated. Invalid data.\n");
		}
	}

	/**
	 * Deletes a product by searching for it by name.
	 *
	 * @param productManager manager used for product deletion
	 * @param scanner        scanner used for user input
	 */
	private static void deleteProduct(PhoenixProductManager productManager, Scanner scanner) {
		System.out.println();
		System.out.print("Enter product name to delete: ");
		String searchProductToDelete = scanner.nextLine();

		boolean productDeleted = productManager.deleteByProductName(searchProductToDelete);

		if (productDeleted) {
			System.out.println();
			System.out.println(searchProductToDelete + " deleted successfully.\n");
		} else {
			System.out.println("\nNo product found\n");
		}
	}

	/**
	 * Displays products filtered by product type selected by the user.
	 *
	 * @param productManager manager used for filtering products
	 * @param scanner        scanner used for user input
	 */
	private static void viewProductsByType(PhoenixProductManager productManager, Scanner scanner) {

		System.out.println();
		System.out.println("1. Base");
		System.out.println("2. Trainer");
		System.out.println("3. Electrical");
		System.out.println("4. Collectible");

		int typeChoice = stringErrorHandlingInt(scanner, "\nChoose product type: ");
		System.out.println();

		ArrayList<PhoenixProduct> productsByType = productManager.filterProductsByType(typeChoice);

		if (productsByType.isEmpty()) {
			System.out.println("\nNo products found.\n");
		} else {
			for (PhoenixProduct product : productsByType) {
				System.out.print(product);
			}
		}
	}

	// ========================================================================================
	// Customer add, view, view all, edit, delete
	// ========================================================================================

	/**
	 * Collects customer details from the user and adds a new customer to the
	 * system.
	 *
	 * @param customerManager manager used for customer creation and validation
	 * @param scanner         scanner used for user input
	 */
	private static void addCustomer(PhoenixCustomerManager customerManager, Scanner scanner) {
		
		System.out.println();
		System.out.print("Enter customer name: ");
		String customerName = scanner.nextLine();

		System.out.print("Enter customer address: ");
		String customerAddress = scanner.nextLine();

		System.out.print("Enter customer email address: ");
		String customerEmail = scanner.nextLine();

		System.out.print("Enter customer phone number: ");
		String customerPhoneNumber = scanner.nextLine();

		boolean customerToAdd = customerManager.addCustomer(customerName, customerAddress, customerEmail,
				customerPhoneNumber);

		if (customerToAdd == false) {
			System.out.println();
			System.out.println("Invalid customer details. Please try again.\n");
			return;
		}

		System.out.println();
		System.out.println(customerName + " added successfully.\n");

	}

	/**
	 * Searches for and displays a single customer by customer ID.
	 *
	 * @param customerManager manager used for customer lookup
	 * @param scanner         scanner used for user input
	 */
	private static void viewCustomer(PhoenixCustomerManager customerManager, Scanner scanner) {

		System.out.println();
		int searchCustomerToView = stringErrorHandlingInt(scanner, "Enter customer ID: ");

		PhoenixCustomer customerToSearch = customerManager.findByCustomerId(searchCustomerToView);

		if (customerToSearch != null) {
			System.out.println();
			System.out.println(customerToSearch);
		} else {
			System.out.println("\nNo Customer found\n");
		}
	}

	/**
	 * Displays all customers currently stored in the system.
	 *
	 * @param customerManager manager used to fetch stored customers
	 */
	private static void viewAllCustomers(PhoenixCustomerManager customerManager) {
		ArrayList<PhoenixCustomer> viewAllCustomers = customerManager.getAllCustomers();

		if (viewAllCustomers.isEmpty()) {
			System.out.println("No customers found");
		} else {
		System.out.println();
			for (PhoenixCustomer customer : viewAllCustomers) {
				System.out.println(customer);
			}
		}
	}

	/**
	 * Edits an existing customer by customer ID.
	 *
	 * @param customerManager manager used for customer lookup and updates
	 * @param scanner         scanner used for user input
	 */
	private static void editCustomer(PhoenixCustomerManager customerManager, Scanner scanner) {

		System.out.println();
		int searchCustomerEdit = stringErrorHandlingInt(scanner, "Enter customer ID: ");

		PhoenixCustomer customerToEdit = customerManager.findByCustomerId(searchCustomerEdit);

		if (customerToEdit != null) {

			System.out.println(customerToEdit);
			System.out.println();

			System.out.print("Enter new customer name: ");
			String newCustomerName = scanner.nextLine();

			System.out.print("Enter new customer address: ");
			String newCustomerAddress = scanner.nextLine();

			System.out.print("Enter new customer email address: ");
			String newCustomerEmail = scanner.nextLine();

			System.out.print("Enter new customer phone number: ");
			String newCustomerPhoneNumber = scanner.nextLine();

			boolean editSuccessful = customerManager.editCustomer(searchCustomerEdit, newCustomerName,
					newCustomerAddress, newCustomerEmail, newCustomerPhoneNumber);

			System.out.println();

			if (editSuccessful) {
				System.out.println(customerToEdit.getCustomerName() + " updated successfully.\n");
			} else {
				System.out.println("Edit failed. Customer not updated.\n");
			}
		}
	}

	/**
	 * Deletes an existing customer by customer ID.
	 *
	 * @param customerManager manager used for customer deletion
	 * @param scanner         scanner used for user input
	 */
	private static void deleteCustomer(PhoenixCustomerManager customerManager, Scanner scanner) {

		System.out.println();
		int searchCustomerToDelete = stringErrorHandlingInt(scanner, "Enter customer ID: ");

		PhoenixCustomer customerToDelete = customerManager.findByCustomerId(searchCustomerToDelete);

		if (customerToDelete != null) {

			String deletedCustomerName = customerToDelete.getCustomerName();
			customerManager.deleteByCustomerId(searchCustomerToDelete);

			System.out.println();
			System.out.println(deletedCustomerName + " deleted successfully.\n");

		} else {
			System.out.println("\nNo customer found\n");
		}
	}

	// ========================================================================================
	// Order add, view, view all, edit, delete
	// ========================================================================================

	/**
	 * Creates a new order for a customer and adds products to that order.
	 *
	 * @param orderManager    manager used for order creation and validation
	 * @param customerManager manager used for customer lookup
	 * @param productManager  manager used for product lookup
	 * @param scanner         scanner used for user input
	 */
	private static void addOrder(PhoenixOrderManager orderManager, PhoenixCustomerManager customerManager,
			PhoenixProductManager productManager, Scanner scanner) {

		System.out.println();
		int customerId = stringErrorHandlingInt(scanner, "Enter customer ID: ");

		PhoenixCustomer customerToSearch = customerManager.findByCustomerId(customerId);

		if (customerToSearch == null) {
			System.out.println("Customer not found");
			return;
		}

		int orderId = orderManager.generateOrderId();
		PhoenixOrder orderToAdd = new PhoenixOrder(orderId, customerToSearch);

		// Add products to the order
		while (true) {

			System.out.print("Enter product: ");
			String productName = scanner.nextLine().trim();

			PhoenixProduct productToSearch = productManager.findByProductName(productName);

			if (productToSearch != null) {

				boolean alreadyInOrder = false;

				// Prevent the same product being added twice
				for (PhoenixProduct product : orderToAdd.getProducts()) {
					if (product.getProductName().equalsIgnoreCase(productToSearch.getProductName())) {
						alreadyInOrder = true;
						break;
					}
				}

				if (alreadyInOrder) {
					System.out.println("Only one per order allowed");
				} else {
					orderToAdd.getProducts().add(productToSearch);
					System.out.println(productToSearch.getProductName() + " added to order");
				}

			} else {
				System.out.println("Product not found");
			}

			boolean addAnother = stringErrorHandlingYesNo(scanner, "Add Another Product? (Yes/No): ");

			if (addAnother == false) {
				break;
			}
		}

		if (orderManager.addOrder(orderToAdd) == false) {
			System.out.println("Order not saved");
			return;
		}

		System.out.println();
		System.out.println("Order " + orderToAdd.getOrderId() + " added successfully.\n");
	}

	/**
	 * Searches for and displays a single order by order ID.
	 *
	 * @param orderManager manager used for order lookup
	 * @param scanner      scanner used for user input
	 */
	private static void viewOrder(PhoenixOrderManager orderManager, Scanner scanner) {

		System.out.println();
		int searchOrderToView = stringErrorHandlingInt(scanner, "Enter Order ID: ");

		PhoenixOrder orderToSearch = orderManager.findByOrderId(searchOrderToView);

		if (orderToSearch != null) {
			System.out.println();
			System.out.println(orderToSearch);
		} else {
			System.out.println("\nNo Order found\n");
		}
	}

	/**
	 * Displays all orders currently stored in the system.
	 *
	 * @param orderManager manager used to fetch stored orders
	 */
	private static void viewAllOrders(PhoenixOrderManager orderManager) {

		ArrayList<PhoenixOrder> viewAllOrders = orderManager.getAllOrders();

		if (viewAllOrders.isEmpty()) {
			System.out.println("No orders found");
		} else {
			System.out.println();
			for (PhoenixOrder order : viewAllOrders) {
				System.out.println(order);

			}
		}
	}

	/**
	 * Edits an order by removing a selected product from it.
	 *
	 * @param orderManager manager used for order lookup and updates
	 * @param scanner      scanner used for user input
	 */
	private static void editOrder(PhoenixOrderManager orderManager, Scanner scanner) {

		System.out.println();
		int searchOrderEdit = stringErrorHandlingInt(scanner, "Enter order ID: ");

		PhoenixOrder orderToEdit = orderManager.findByOrderId(searchOrderEdit);

		if (orderToEdit == null) {
			System.out.println("\nNo order found\n");
			return;
		}

		System.out.println(orderToEdit);
		System.out.println();

		System.out.print("Enter product to remove from order: ");
		String productToRemove = scanner.nextLine();

		ArrayList<PhoenixProduct> newProducts = new ArrayList<>();

		// Build a replacement list without the removed product
		for (PhoenixProduct product : orderToEdit.getProducts()) {
			if (product.getProductName().equalsIgnoreCase(productToRemove) == false) {
				newProducts.add(product);
			}
		}

		if (newProducts.size() == orderToEdit.getProducts().size()) {
			System.out.println("\nProduct not found in order\n");
			return;
		}

		boolean validation = orderManager.editOrder(searchOrderEdit, newProducts);

		System.out.println();

		if (validation) {
			System.out.println("Order updated successfully.\n");
		} else {
			System.out.println("Edit failed. Order not updated.\n");
		}
	}

	/**
	 * Deletes an order by order ID.
	 *
	 * @param orderManager manager used for order deletion
	 * @param scanner      scanner used for user input
	 */
	private static void deleteOrder(PhoenixOrderManager orderManager, Scanner scanner) {

		System.out.println();
		int searchOrderDelete = stringErrorHandlingInt(scanner, "Enter Order ID to delete: ");

		PhoenixOrder orderToDelete = orderManager.findByOrderId(searchOrderDelete);

		if (orderToDelete != null) {

			int deletedOrderId = orderToDelete.getOrderId();

			boolean validation = orderManager.deleteByOrderId(searchOrderDelete);

			if (validation) {
				System.out.println();
				System.out.println("Order " + deletedOrderId + " deleted successfully.\n");
			} else {
				System.out.println("\nDelete failed. Order not deleted.\n");
			}

		} else {
			System.out.println("\nNo order found\n");
		}
	}

	// ========================================================================================
	// Error handling (int double and boolean)
	// ========================================================================================

	private static int stringErrorHandlingInt(Scanner scanner, String message) {
		while (true) {
			System.out.print(message);
			try {
				return Integer.parseInt(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("\nEnter a whole number.");
			}
		}
	}

	private static double stringErrorHandlingDouble(Scanner scanner, String message) {
		while (true) {
			System.out.print(message);
			try {
				return Double.parseDouble(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("\nEnter a number.");
			}
		}
	}

	private static boolean stringErrorHandlingYesNo(Scanner scanner, String message) {
		while (true) {
			System.out.print(message);
			String input = scanner.nextLine().trim().toLowerCase();

			if (input.equals("y") || input.equals("yes"))
				return true;
			if (input.equals("n") || input.equals("no"))
				return false;

			System.out.println("\nPlease enter yes/no or y/n.");
		}
	}
}
