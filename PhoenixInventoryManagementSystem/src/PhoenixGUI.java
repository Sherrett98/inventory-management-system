
// Student Number: 24805748
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * Graphical user interface for the Phoenix Inventory System.
 *
 * References (Java Swing, Oracle): JOptionPane dialogs:
 * https://docs.oracle.com/javase/tutorial/uiswing/components/dialog.html
 *
 * ActionListener and event handling:
 * https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
 *
 * WindowListener / WindowAdapter (window closing):
 * https://docs.oracle.com/javase/tutorial/uiswing/events/windowlistener.html
 */

public class PhoenixGUI implements ActionListener {

	private JFrame frame;
	private JTabbedPane tab;

	private JTextArea productArea;
	private JTextArea customerArea;
	private JTextArea orderArea;

	private PhoenixProductManager productManager;
	private PhoenixCustomerManager customerManager;
	private PhoenixOrderManager orderManager;

	private JButton saveButton;

	private JButton addProductButton;
	private JButton viewProductButton;
	private JButton viewAllProductsButton;
	private JButton editProductButton;
	private JButton deleteProductButton;

	private JButton addCustomerButton;
	private JButton viewCustomerButton;
	private JButton viewAllCustomersButton;
	private JButton editCustomerButton;
	private JButton deleteCustomerButton;

	private JButton addOrderButton;
	private JButton viewOrderButton;
	private JButton viewAllOrdersButton;
	private JButton editOrderButton;
	private JButton deleteOrderButton;

	public PhoenixGUI(PhoenixProductManager productManager, PhoenixCustomerManager customerManager,
			PhoenixOrderManager orderManager) {

		this.productManager = productManager;
		this.customerManager = customerManager;
		this.orderManager = orderManager;
	}

	public void buildGUI() {

		frame = new JFrame("Phoenix Reselling Stock Control System");
		frame.getContentPane().setLayout(new BorderLayout());

		tab = new JTabbedPane();
		tab.addTab("Products", productGUI());
		tab.addTab("Customers", customerGUI());
		tab.addTab("Orders", orderGUI());

		JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
		saveButton = new JButton("Save");
		saveButton.addActionListener(this);
		topBar.add(saveButton);

		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.addWindowListener(new WindowAdapter() {

			@Override
			public void windowClosing(WindowEvent e) {
				int choice = JOptionPane.showConfirmDialog(frame, "Have you saved your work?", "Exit",
						JOptionPane.YES_NO_CANCEL_OPTION);

				if (choice == JOptionPane.YES_OPTION) {
					frame.dispose();
				} else if (choice == JOptionPane.NO_OPTION) {
					saveAll();
					frame.dispose();
				}
			}
		});

		frame.getContentPane().add(topBar, BorderLayout.NORTH);
		frame.getContentPane().add(tab, BorderLayout.CENTER);

		frame.setSize(800, 600);
		frame.setLocationRelativeTo(null);

		tab.setSelectedIndex(0);
		refreshProductsDisplay();
		refreshCustomersDisplay();
		refreshOrdersDisplay();

		frame.setVisible(true);
	}

	private void saveAll() {
		try {
			productManager.saveProducts();
			customerManager.saveCustomers();
			orderManager.saveOrders();

			JOptionPane.showMessageDialog(frame, "Saved successfully.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(frame, "Save failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private JPanel productGUI() {

		JPanel productPanel = new JPanel(new BorderLayout());
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));

		addProductButton = new JButton("Add product");
		addProductButton.addActionListener(this);
		buttonPanel.add(addProductButton);

		viewProductButton = new JButton("View product");
		viewProductButton.addActionListener(this);
		buttonPanel.add(viewProductButton);

		viewAllProductsButton = new JButton("View all products");
		viewAllProductsButton.addActionListener(this);
		buttonPanel.add(viewAllProductsButton);

		editProductButton = new JButton("Edit product");
		editProductButton.addActionListener(this);
		buttonPanel.add(editProductButton);

		deleteProductButton = new JButton("Delete product");
		deleteProductButton.addActionListener(this);
		buttonPanel.add(deleteProductButton);

		productPanel.add(buttonPanel, BorderLayout.NORTH);

		productArea = new JTextArea(50, 50);
		productArea.setEditable(false);
		productArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		productArea.setMargin(new Insets(8, 10, 8, 10));

		JScrollPane scrollPane = new JScrollPane(productArea);
		productPanel.add(scrollPane, BorderLayout.CENTER);

		return productPanel;
	}

	private JPanel customerGUI() {

		JPanel customerPanel = new JPanel(new BorderLayout());
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));

		addCustomerButton = new JButton("Add customer");
		addCustomerButton.addActionListener(this);
		buttonPanel.add(addCustomerButton);

		viewCustomerButton = new JButton("View customer");
		viewCustomerButton.addActionListener(this);
		buttonPanel.add(viewCustomerButton);

		viewAllCustomersButton = new JButton("View all customers");
		viewAllCustomersButton.addActionListener(this);
		buttonPanel.add(viewAllCustomersButton);

		editCustomerButton = new JButton("Edit customer");
		editCustomerButton.addActionListener(this);
		buttonPanel.add(editCustomerButton);

		deleteCustomerButton = new JButton("Delete customer");
		deleteCustomerButton.addActionListener(this);
		buttonPanel.add(deleteCustomerButton);

		customerPanel.add(buttonPanel, BorderLayout.NORTH);

		customerArea = new JTextArea(50, 50);
		customerArea.setEditable(false);
		customerArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		customerArea.setMargin(new Insets(8, 10, 8, 10));

		JScrollPane scrollPane = new JScrollPane(customerArea);
		customerPanel.add(scrollPane, BorderLayout.CENTER);

		return customerPanel;
	}

	private JPanel orderGUI() {

		JPanel orderPanel = new JPanel(new BorderLayout());

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));

		addOrderButton = new JButton("Add order");
		addOrderButton.addActionListener(this);
		buttonPanel.add(addOrderButton);

		viewOrderButton = new JButton("View order");
		viewOrderButton.addActionListener(this);
		buttonPanel.add(viewOrderButton);

		viewAllOrdersButton = new JButton("View all orders");
		viewAllOrdersButton.addActionListener(this);
		buttonPanel.add(viewAllOrdersButton);

		editOrderButton = new JButton("Edit order");
		editOrderButton.addActionListener(this);
		buttonPanel.add(editOrderButton);

		deleteOrderButton = new JButton("Delete order");
		deleteOrderButton.addActionListener(this);
		buttonPanel.add(deleteOrderButton);

		orderPanel.add(buttonPanel, BorderLayout.NORTH);

		orderArea = new JTextArea(50, 50);
		orderArea.setEditable(false);
		orderArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		orderArea.setMargin(new Insets(8, 10, 8, 10));

		JScrollPane scrollPane = new JScrollPane(orderArea);
		orderPanel.add(scrollPane, BorderLayout.CENTER);

		return orderPanel;
	}

	private void refreshProductsDisplay() {

		if (productArea == null)
			return;

		productArea.setText("");

		productArea.append("PRODUCT LIST\n");
		productArea.append("============================================================\n\n");

		ArrayList<PhoenixProduct> products = productManager.getAllProducts();

		if (products.isEmpty()) {
			productArea.setText("No products found");
			return;
		}

		for (PhoenixProduct product : products) {
			productArea.append(product.toString() + "\n");
			productArea.append("------------------------------------------------------------\n\n");
		}

		productArea.setCaretPosition(0);
	}

	private void refreshCustomersDisplay() {

		if (customerArea == null)
			return;

		customerArea.setText("");
		customerArea.append("CUSTOMER LIST\n");
		customerArea.append("============================================================\n\n");

		ArrayList<PhoenixCustomer> customers = customerManager.getAllCustomers();

		if (customers.isEmpty()) {
			customerArea.setText("No customers found");
			return;
		}

		for (PhoenixCustomer customer : customers) {
			customerArea.append(customer.toString() + "\n");
			customerArea.append("------------------------------------------------------------\n\n");
		}

		customerArea.setCaretPosition(0);
	}

	private void refreshOrdersDisplay() {

		if (orderArea == null)
			return;

		orderArea.setText("");
		orderArea.append("ORDER LIST\n");
		orderArea.append("============================================================\n\n");

		ArrayList<PhoenixOrder> orders = orderManager.getAllOrders();

		if (orders.isEmpty()) {
			orderArea.setText("No orders found");
			return;
		}

		for (PhoenixOrder order : orders) {
			orderArea.append(order.toString());
			orderArea.append("------------------------------------------------------------\n\n");
		}

		orderArea.setCaretPosition(0);
	}

	private void addProduct() {

		String[] options = { "Base", "Trainer", "Electrical", "Collectible" };

		int choice = JOptionPane.showOptionDialog(frame, "Select product type", "Add product",
				JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, null);

		if (choice == -1) {
			return;
		}
		if (choice == 0) {
			addBaseProduct();
		} else if (choice == 1) {
			addTrainerProduct();
		} else if (choice == 2) {
			addElectricalProduct();
		} else if (choice == 3) {
			addCollectibleProduct();
		}
	}

	private void addBaseProduct() {

		JTextField nameField = new JTextField(20);
		JTextField buyPriceField = new JTextField(20);
		JTextField sellPriceField = new JTextField(20);
		JTextField quantityField = new JTextField(20);
		JTextField categoryField = new JTextField(20);
		JTextField conditionField = new JTextField(20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Add Base product", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String name = nameField.getText().trim();
			double buyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double sellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int quantity = Integer.parseInt(quantityField.getText().trim());
			String category = categoryField.getText().trim();
			String condition = conditionField.getText().trim();

			PhoenixProduct productToAdd = new PhoenixProduct(0, name, buyPrice, sellPrice, quantity, category,
					condition);

			if (productManager.addProduct(productToAdd) == false) {
				JOptionPane.showMessageDialog(frame, "Product could not be added");
				return;
			}
			JOptionPane.showMessageDialog(frame, "Base product added successfully");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void addTrainerProduct() {
		// Base fields
		JTextField nameField = new JTextField(20);
		JTextField buyPriceField = new JTextField(20);
		JTextField sellPriceField = new JTextField(20);
		JTextField quantityField = new JTextField(20);
		JTextField categoryField = new JTextField(20);
		JTextField conditionField = new JTextField(20);

		// Trainer fields
		JTextField trainerBrandField = new JTextField(20);
		JTextField trainerModelField = new JTextField(20);
		JTextField trainerColourField = new JTextField(20);
		JTextField trainerSizeField = new JTextField(20);
		JTextField trainerYearReleasedField = new JTextField(20);
		JCheckBox trainerBoxIncludedBox = new JCheckBox("Box included");
		JCheckBox trainerDeadstockBox = new JCheckBox("Deadstock");

		JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		panel.add(new JLabel("Brand"));
		panel.add(trainerBrandField);
		panel.add(new JLabel("Model"));
		panel.add(trainerModelField);
		panel.add(new JLabel("Colour"));
		panel.add(trainerColourField);
		panel.add(new JLabel("Size"));
		panel.add(trainerSizeField);
		panel.add(new JLabel("Year released"));
		panel.add(trainerYearReleasedField);
		panel.add(trainerBoxIncludedBox);
		panel.add(trainerDeadstockBox);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Add Trainer product", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String name = nameField.getText().trim();
			double buyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double sellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int quantity = Integer.parseInt(quantityField.getText().trim());
			String category = categoryField.getText().trim();
			String condition = conditionField.getText().trim();

			String brand = trainerBrandField.getText().trim();
			String model = trainerModelField.getText().trim();
			String colour = trainerColourField.getText().trim();
			String size = trainerSizeField.getText().trim();
			int yearReleased = Integer.parseInt(trainerYearReleasedField.getText().trim());
			boolean boxIncluded = trainerBoxIncludedBox.isSelected();
			boolean deadstock = trainerDeadstockBox.isSelected();

			PhoenixProduct productToAdd = new TrainerProduct(0, name, buyPrice, sellPrice, quantity, category,
					condition, brand, model, colour, size, yearReleased, boxIncluded, deadstock);

			if (productManager.addProduct(productToAdd) == false) {
				JOptionPane.showMessageDialog(frame, "Product could not be added");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Trainer product added successfully");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void addElectricalProduct() {
		// Base fields
		JTextField nameField = new JTextField(20);
		JTextField buyPriceField = new JTextField(20);
		JTextField sellPriceField = new JTextField(20);
		JTextField quantityField = new JTextField(20);
		JTextField categoryField = new JTextField(20);
		JTextField conditionField = new JTextField(20);

		// Electrical fields
		JTextField electricalBrandField = new JTextField(20);
		JTextField electricalModelField = new JTextField(20);
		JTextField electricalSerialNumberField = new JTextField(20);
		JTextField electricalWarrantyMonthsField = new JTextField(20);
		JTextField electricalStorageGbField = new JTextField(20);
		JTextField electricalNotesField = new JTextField(20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		panel.add(new JLabel("Brand"));
		panel.add(electricalBrandField);
		panel.add(new JLabel("Model"));
		panel.add(electricalModelField);
		panel.add(new JLabel("Serial number"));
		panel.add(electricalSerialNumberField);
		panel.add(new JLabel("Warranty months"));
		panel.add(electricalWarrantyMonthsField);
		panel.add(new JLabel("Storage (GB)"));
		panel.add(electricalStorageGbField);
		panel.add(new JLabel("Notes"));
		panel.add(electricalNotesField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Add Electrical product", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String name = nameField.getText().trim();
			double buyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double sellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int quantity = Integer.parseInt(quantityField.getText().trim());
			String category = categoryField.getText().trim();
			String condition = conditionField.getText().trim();

			String brand = electricalBrandField.getText().trim();
			String model = electricalModelField.getText().trim();
			String serialNumber = electricalSerialNumberField.getText().trim();
			int warrantyMonths = Integer.parseInt(electricalWarrantyMonthsField.getText().trim());
			int storageGb = Integer.parseInt(electricalStorageGbField.getText().trim());
			String notes = electricalNotesField.getText().trim();

			PhoenixProduct productToAdd = new ElectricalProduct(0, name, buyPrice, sellPrice, quantity, category,
					condition, brand, model, serialNumber, warrantyMonths, storageGb, notes);

			if (productManager.addProduct(productToAdd) == false) {
				JOptionPane.showMessageDialog(frame, "Product could not be added");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Electrical product added successfully");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void addCollectibleProduct() {
		// Base fields
		JTextField nameField = new JTextField(20);
		JTextField buyPriceField = new JTextField(20);
		JTextField sellPriceField = new JTextField(20);
		JTextField quantityField = new JTextField(20);
		JTextField categoryField = new JTextField(20);
		JTextField conditionField = new JTextField(20);

		// Collectible fields
		JTextField collectibleEditionField = new JTextField(20);
		JTextField collectibleEditionSizeField = new JTextField(20);
		JTextField collectibleReleaseYearField = new JTextField(20);
		JCheckBox collectibleAuthenticatedBox = new JCheckBox("Authenticated");
		JCheckBox collectibleBoxedBox = new JCheckBox("Boxed");
		JTextField collectibleNotesField = new JTextField(20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		panel.add(new JLabel("Edition"));
		panel.add(collectibleEditionField);
		panel.add(new JLabel("Edition size"));
		panel.add(collectibleEditionSizeField);
		panel.add(new JLabel("Release year"));
		panel.add(collectibleReleaseYearField);
		panel.add(collectibleAuthenticatedBox);
		panel.add(collectibleBoxedBox);
		panel.add(new JLabel("Notes"));
		panel.add(collectibleNotesField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Add Collectible product",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String name = nameField.getText().trim();
			double buyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double sellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int quantity = Integer.parseInt(quantityField.getText().trim());
			String category = categoryField.getText().trim();
			String condition = conditionField.getText().trim();

			String edition = collectibleEditionField.getText().trim();
			int editionSize = Integer.parseInt(collectibleEditionSizeField.getText().trim());
			int releaseYear = Integer.parseInt(collectibleReleaseYearField.getText().trim());
			boolean authenticated = collectibleAuthenticatedBox.isSelected();
			boolean boxed = collectibleBoxedBox.isSelected();
			String notes = collectibleNotesField.getText().trim();

			PhoenixProduct productToAdd = new CollectibleProduct(0, name, buyPrice, sellPrice, quantity, category,
					condition, edition, editionSize, releaseYear, authenticated, boxed, notes);

			if (productManager.addProduct(productToAdd) == false) {
				JOptionPane.showMessageDialog(frame, "Product could not be added");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Collectible product added successfully");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void viewProduct() {
		String name = JOptionPane.showInputDialog(frame, "Enter product name to view", "View product",
				JOptionPane.PLAIN_MESSAGE);

		if (name == null)
			return;

		name = name.trim();
		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter product name");
			return;
		}

		PhoenixProduct productToSearch = productManager.findByProductName(name);

		tab.setSelectedIndex(0);
		productArea.setText("");

		if (productToSearch == null) {
			productArea.setText("Product not found");
			return;
		}

		productArea.append("PRODUCT\n");
		productArea.append("============================================================\n\n");
		productArea.append(productToSearch.toString() + "\n");
		productArea.setCaretPosition(0);
	}

	private void viewAllProducts() {

		tab.setSelectedIndex(0);
		refreshProductsDisplay();
	}

	private void editProduct() {
		String searchName = JOptionPane.showInputDialog(frame, "Enter product name to edit", "Edit product",
				JOptionPane.PLAIN_MESSAGE);

		if (searchName == null)
			return;

		searchName = searchName.trim();
		if (searchName.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter product name");
			return;
		}

		PhoenixProduct product = productManager.findByProductName(searchName);
		if (product == null) {
			JOptionPane.showMessageDialog(frame, "Product not found");
			return;
		}

		if (product instanceof TrainerProduct) {
			editTrainerProduct(searchName, (TrainerProduct) product);
		} else if (product instanceof ElectricalProduct) {
			editElectricalProduct(searchName, (ElectricalProduct) product);
		} else if (product instanceof CollectibleProduct) {
			editCollectibleProduct(searchName, (CollectibleProduct) product);
		} else {
			editBaseProduct(searchName, product);
		}
	}

	private void editBaseProduct(String searchName, PhoenixProduct product) {

		JTextField idField = new JTextField(String.valueOf(product.getProductId()), 20);
		idField.setEditable(false);
		JTextField nameField = new JTextField(product.getProductName(), 20);
		JTextField buyPriceField = new JTextField(String.valueOf(product.getBuyPrice()), 20);
		JTextField sellPriceField = new JTextField(String.valueOf(product.getAverageSellPrice()), 20);
		JTextField quantityField = new JTextField(String.valueOf(product.getQuantity()), 20);
		JTextField categoryField = new JTextField(product.getCategory(), 20);
		JTextField conditionField = new JTextField(product.getCondition(), 20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
		panel.add(new JLabel("Product ID"));
		panel.add(idField);
		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity in stock"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Edit Base product", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String newName = nameField.getText().trim();
			double newBuyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double newSellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int newQuantity = Integer.parseInt(quantityField.getText().trim());
			String newCategory = categoryField.getText().trim();
			String newCondition = conditionField.getText().trim();

			boolean editSuccessful = productManager.editProductBaseFields(searchName, newName, newBuyPrice,
					newSellPrice, newQuantity, newCategory, newCondition);

			if (editSuccessful == false) {
				JOptionPane.showMessageDialog(frame, "Edit failed");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Product updated");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void editTrainerProduct(String searchName, TrainerProduct trainer) {

		JTextField idField = new JTextField(String.valueOf(trainer.getProductId()), 20);
		idField.setEditable(false);
		JTextField nameField = new JTextField(trainer.getProductName(), 20);
		JTextField buyPriceField = new JTextField(String.valueOf(trainer.getBuyPrice()), 20);
		JTextField sellPriceField = new JTextField(String.valueOf(trainer.getAverageSellPrice()), 20);
		JTextField quantityField = new JTextField(String.valueOf(trainer.getQuantity()), 20);
		JTextField categoryField = new JTextField(trainer.getCategory(), 20);
		JTextField conditionField = new JTextField(trainer.getCondition(), 20);

		JTextField brandField = new JTextField(trainer.getBrand(), 20);
		JTextField modelField = new JTextField(trainer.getModel(), 20);
		JTextField colourField = new JTextField(trainer.getColour(), 20);
		JTextField sizeField = new JTextField(trainer.getSize(), 20);
		JTextField releaseYearField = new JTextField(String.valueOf(trainer.getReleaseYear()), 20);
		releaseYearField.setEditable(false);
		JCheckBox boxIncludedBox = new JCheckBox("Box included", trainer.isBoxIncluded());
		JCheckBox deadStockBox = new JCheckBox("Deadstock", trainer.isDeadstock());
		deadStockBox.setEnabled(false);

		JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
		panel.add(new JLabel("Product ID"));
		panel.add(idField);
		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity in stock"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		panel.add(new JLabel("Brand"));
		panel.add(brandField);
		panel.add(new JLabel("Model"));
		panel.add(modelField);
		panel.add(new JLabel("Colour"));
		panel.add(colourField);
		panel.add(new JLabel("Size"));
		panel.add(sizeField);
		panel.add(new JLabel("Release year"));
		panel.add(releaseYearField);
		panel.add(boxIncludedBox);
		panel.add(deadStockBox);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Edit Trainer product", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String newName = nameField.getText().trim();
			double newBuyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double newSellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int newQuantity = Integer.parseInt(quantityField.getText().trim());
			String newCategory = categoryField.getText().trim();
			String newCondition = conditionField.getText().trim();

			String newBrand = brandField.getText().trim();
			String newModel = modelField.getText().trim();
			String newColour = colourField.getText().trim();
			String newSize = sizeField.getText().trim();
			boolean newBoxIncluded = boxIncludedBox.isSelected();

			boolean editSuccessful = productManager.editTrainerProduct(searchName, newName, newBuyPrice, newSellPrice,
					newQuantity, newCategory, newCondition, newBrand, newModel, newColour, newSize, newBoxIncluded);

			if (editSuccessful == false) {
				JOptionPane.showMessageDialog(frame, "Edit failed");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Trainer product updated");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void editElectricalProduct(String searchName, ElectricalProduct electrical) {

		JTextField idField = new JTextField(String.valueOf(electrical.getProductId()), 20);
		idField.setEditable(false);
		JTextField nameField = new JTextField(electrical.getProductName(), 20);
		JTextField buyPriceField = new JTextField(String.valueOf(electrical.getBuyPrice()), 20);
		JTextField sellPriceField = new JTextField(String.valueOf(electrical.getAverageSellPrice()), 20);
		JTextField quantityField = new JTextField(String.valueOf(electrical.getQuantity()), 20);
		JTextField categoryField = new JTextField(electrical.getCategory(), 20);
		JTextField conditionField = new JTextField(electrical.getCondition(), 20);

		JTextField brandField = new JTextField(electrical.getBrand(), 20);
		JTextField modelField = new JTextField(electrical.getModel(), 20);

		JTextField serialNumberField = new JTextField(electrical.getSerialNumber(), 20);
		serialNumberField.setEditable(false);
		JTextField warrantyMonthsField = new JTextField(String.valueOf(electrical.getWarrantyMonths()), 20);
		warrantyMonthsField.setEditable(false);
		JTextField storageGbField = new JTextField(String.valueOf(electrical.getStorageGb()), 20);
		JTextField notesField = new JTextField(electrical.getNotes(), 20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
		panel.add(new JLabel("Product ID"));
		panel.add(idField);
		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity in stock"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		panel.add(new JLabel("Brand"));
		panel.add(brandField);
		panel.add(new JLabel("Model"));
		panel.add(modelField);
		panel.add(new JLabel("Serial number"));
		panel.add(serialNumberField);
		panel.add(new JLabel("Warranty (months)"));
		panel.add(warrantyMonthsField);
		panel.add(new JLabel("Storage (GB)"));
		panel.add(storageGbField);
		panel.add(new JLabel("Notes"));
		panel.add(notesField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Edit Electrical product",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String newName = nameField.getText().trim();
			double newBuyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double newSellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int newQuantity = Integer.parseInt(quantityField.getText().trim());
			String newCategory = categoryField.getText().trim();
			String newCondition = conditionField.getText().trim();

			String newBrand = brandField.getText().trim();
			String newModel = modelField.getText().trim();
			int newStorageGb = Integer.parseInt(storageGbField.getText().trim());
			String newNotes = notesField.getText().trim();

			boolean editSuccessful = productManager.editElectricalProduct(searchName, newName, newBuyPrice,
					newSellPrice, newQuantity, newCategory, newCondition, newBrand, newModel, newStorageGb, newNotes);

			if (editSuccessful == false) {
				JOptionPane.showMessageDialog(frame, "Edit failed");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Electrical product updated");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void editCollectibleProduct(String searchName, CollectibleProduct collectible) {

		JTextField idField = new JTextField(String.valueOf(collectible.getProductId()), 20);
		idField.setEditable(false);
		JTextField editionField = new JTextField(collectible.getEdition(), 20);
		editionField.setEditable(false);
		JTextField editionSizeField = new JTextField(String.valueOf(collectible.getEditionSize()), 20);
		editionSizeField.setEditable(false);
		JTextField releaseYearField = new JTextField(String.valueOf(collectible.getReleaseYear()), 20);
		releaseYearField.setEditable(false);
		JTextField nameField = new JTextField(collectible.getProductName(), 20);
		JTextField buyPriceField = new JTextField(String.valueOf(collectible.getBuyPrice()), 20);
		JTextField sellPriceField = new JTextField(String.valueOf(collectible.getAverageSellPrice()), 20);
		JTextField quantityField = new JTextField(String.valueOf(collectible.getQuantity()), 20);
		JTextField categoryField = new JTextField(collectible.getCategory(), 20);
		JTextField conditionField = new JTextField(collectible.getCondition(), 20);

		JCheckBox authenticatedBox = new JCheckBox("Authenticated", collectible.isAuthenticated());
		JCheckBox boxedBox = new JCheckBox("Boxed", collectible.isBoxed());
		JTextField notesField = new JTextField(collectible.getNotes(), 20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
		panel.add(new JLabel("Product ID"));
		panel.add(idField);
		panel.add(new JLabel("Name"));
		panel.add(nameField);
		panel.add(new JLabel("Buy price"));
		panel.add(buyPriceField);
		panel.add(new JLabel("Average sell price"));
		panel.add(sellPriceField);
		panel.add(new JLabel("Quantity in stock"));
		panel.add(quantityField);
		panel.add(new JLabel("Category"));
		panel.add(categoryField);
		panel.add(new JLabel("Condition"));
		panel.add(conditionField);

		panel.add(new JLabel("Edition"));
		panel.add(editionField);
		panel.add(new JLabel("Edition size"));
		panel.add(editionSizeField);
		panel.add(new JLabel("Release year"));
		panel.add(releaseYearField);
		panel.add(authenticatedBox);
		panel.add(boxedBox);
		panel.add(new JLabel("Notes"));
		panel.add(notesField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Edit Collectible product",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		try {
			String newName = nameField.getText().trim();
			double newBuyPrice = Double.parseDouble(buyPriceField.getText().trim());
			double newSellPrice = Double.parseDouble(sellPriceField.getText().trim());
			int newQuantity = Integer.parseInt(quantityField.getText().trim());
			String newCategory = categoryField.getText().trim();
			String newCondition = conditionField.getText().trim();

			boolean newAuthenticated = authenticatedBox.isSelected();
			boolean newBoxed = boxedBox.isSelected();
			String newNotes = notesField.getText().trim();

			boolean editSuccessful = productManager.editCollectibleProduct(searchName, newName, newBuyPrice,
					newSellPrice, newQuantity, newCategory, newCondition, newAuthenticated, newBoxed, newNotes);

			if (editSuccessful == false) {
				JOptionPane.showMessageDialog(frame, "Edit failed. Product could not be updated");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Collectible product updated");
			tab.setSelectedIndex(0);
			refreshProductsDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Invalid number entered");
		}
	}

	private void deleteProduct() {

		String name = JOptionPane.showInputDialog(frame, "Enter product name to delete", "Delete product",
				JOptionPane.PLAIN_MESSAGE);

		if (name == null)
			return;

		name = name.trim();
		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter product name");
			return;
		}

		int confirmDelete = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete this product?",
				"Delete product", JOptionPane.YES_NO_OPTION);

		if (confirmDelete != JOptionPane.YES_OPTION)
			return;

		boolean productToDelete = productManager.deleteByProductName(name);

		if (productToDelete == false) {
			JOptionPane.showMessageDialog(frame, "Product not found");
			return;
		}

		JOptionPane.showMessageDialog(frame, "Product deleted successfully");
		tab.setSelectedIndex(0);
		refreshProductsDisplay();

	}

	private void addCustomer() {

		JTextField nameField = new JTextField(20);
		JTextField addressField = new JTextField(20);
		JTextField emailField = new JTextField(20);
		JTextField numberField = new JTextField(20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

		panel.add(new JLabel("Customer name"));
		panel.add(nameField);
		panel.add(new JLabel("Customer address"));
		panel.add(addressField);
		panel.add(new JLabel("Customer email address"));
		panel.add(emailField);
		panel.add(new JLabel("Customer phone number"));
		panel.add(numberField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Add customer", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		String name = nameField.getText().trim();
		String address = addressField.getText().trim();
		String email = emailField.getText().trim();
		String number = numberField.getText().trim();

		boolean customerToAdd = customerManager.addCustomer(name, address, email, number);

		if (customerToAdd == false) {
			JOptionPane.showMessageDialog(frame, "Customer could not be added");
			return;
		}

		JOptionPane.showMessageDialog(frame, "Customer added successfully");

		tab.setSelectedIndex(1);
		refreshCustomersDisplay();

	}

	private void viewCustomer() {
		String id = JOptionPane.showInputDialog(frame, "Enter customer ID to view", "View customer",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter customer ID");
			return;
		}

		try {
			int customerId = Integer.parseInt(id);
			PhoenixCustomer customerToSearch = customerManager.findByCustomerId(customerId);

			tab.setSelectedIndex(1);
			customerArea.setText("");

			if (customerToSearch == null) {
				customerArea.setText("Customer not found");
				return;
			}

			customerArea.append("CUSTOMER\n");
			customerArea.append("============================================================\n\n");
			customerArea.append(customerToSearch.toString() + "\n");
			customerArea.setCaretPosition(0);

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Customer ID must be a number");
		}
	}

	private void viewAllCustomers() {

		tab.setSelectedIndex(1);
		refreshCustomersDisplay();
	}

	private void editCustomer() {

		String id = JOptionPane.showInputDialog(frame, "Enter customer ID to edit", "Edit customer",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter customer ID");
			return;
		}

		int customerId;

		try {
			customerId = Integer.parseInt(id);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Customer ID must be a number");
			return;
		}

		PhoenixCustomer customer = customerManager.findByCustomerId(customerId);

		if (customer == null) {
			JOptionPane.showMessageDialog(frame, "Customer not found");
			return;
		}
		JTextField idField = new JTextField(String.valueOf(customer.getCustomerId()), 20);
		idField.setEditable(false);
		JTextField nameField = new JTextField(customer.getCustomerName(), 20);
		JTextField addressField = new JTextField(customer.getCustomerAddress(), 20);
		JTextField emailField = new JTextField(customer.getCustomerEmail(), 20);
		JTextField numberField = new JTextField(customer.getCustomerPhoneNumber(), 20);

		JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));

		panel.add(new JLabel("Customer ID"));
		panel.add(idField);
		panel.add(new JLabel("Customer name"));
		panel.add(nameField);
		panel.add(new JLabel("Customer address"));
		panel.add(addressField);
		panel.add(new JLabel("Customer email address"));
		panel.add(emailField);
		panel.add(new JLabel("Customer phone number"));
		panel.add(numberField);

		int result = JOptionPane.showConfirmDialog(frame, panel, "Edit customer", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result != JOptionPane.OK_OPTION)
			return;

		String newName = nameField.getText().trim();
		String newAddress = addressField.getText().trim();
		String newEmail = emailField.getText().trim();
		String newNumber = numberField.getText().trim();

		boolean edited = customerManager.editCustomer(customerId, newName, newAddress, newEmail, newNumber);

		if (edited == false) {
			JOptionPane.showMessageDialog(frame, "Edit failed Customer could not be updated");
			return;
		}

		JOptionPane.showMessageDialog(frame, "Customer updated successfully");

		tab.setSelectedIndex(1);
		refreshCustomersDisplay();

	}

	private void deleteCustomer() {

		String id = JOptionPane.showInputDialog(frame, "Enter customer ID to delete", "Delete customer",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter customer ID");
			return;
		}

		try {

			int customerId = Integer.parseInt(id);

			int confirmDelete = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete this customer?",
					"Delete customer", JOptionPane.YES_NO_OPTION);

			if (confirmDelete != JOptionPane.YES_OPTION)
				return;

			boolean customerToDelete = customerManager.deleteByCustomerId(customerId);

			if (customerToDelete == false) {
				JOptionPane.showMessageDialog(frame, "Customer not found");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Customer deleted successfully");

			tab.setSelectedIndex(1);
			refreshCustomersDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Customer ID must be a number");
		}
	}

	private void addOrder() {

		String id = JOptionPane.showInputDialog(frame, "Enter customer ID for this order", "Add order",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter customer ID");
			return;
		}

		int customerId;
		try {
			customerId = Integer.parseInt(id);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Customer ID must be a number");
			return;
		}

		PhoenixCustomer customerToSearch = customerManager.findByCustomerId(customerId);
		if (customerToSearch == null) {
			JOptionPane.showMessageDialog(frame, "Customer not found");
			return;
		}

		PhoenixOrder orderToAdd = new PhoenixOrder(0, customerToSearch);

		while (true) {

			String productName = JOptionPane.showInputDialog(frame, "Enter product name to add", "Add product to order",
					JOptionPane.PLAIN_MESSAGE);

			if (productName == null)
				break;

			productName = productName.trim();
			if (productName.isEmpty()) {
				JOptionPane.showMessageDialog(frame, "Enter product name");
				continue;
			}

			PhoenixProduct productToSearch = productManager.findByProductName(productName);

			if (productToSearch == null) {
				JOptionPane.showMessageDialog(frame, "Product not found");
			} else {

				if (productToSearch.getQuantity() <= 0) {
					JOptionPane.showMessageDialog(frame, "That product has no stock");
					continue;
				}

				boolean alreadyInOrder = false;

				for (PhoenixProduct product : orderToAdd.getProducts()) {
					if (product.getProductName().equalsIgnoreCase(productToSearch.getProductName())) {
						alreadyInOrder = true;
						break;
					}
				}

				if (alreadyInOrder) {
					JOptionPane.showMessageDialog(frame, "Only one per order allowed");
				} else {
					orderToAdd.getProducts().add(productToSearch);
					JOptionPane.showMessageDialog(frame, productToSearch.getProductName() + " added to order");
				}
			}

			int addAnother = JOptionPane.showConfirmDialog(frame, "Add another product?", "Add order",
					JOptionPane.YES_NO_OPTION);

			if (addAnother != JOptionPane.YES_OPTION) {
				break;
			}

		}
		if (orderToAdd.getProducts().isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Cannot save an empty order");
			return;
		}

		if (orderManager.addOrder(orderToAdd) == false) {
			JOptionPane.showMessageDialog(frame, "Order not saved");
			return;
		}

		JOptionPane.showMessageDialog(frame, "Order added successfully");

		tab.setSelectedIndex(2);
		refreshOrdersDisplay();

	}

	private void viewOrder() {
		String id = JOptionPane.showInputDialog(frame, "Enter order ID to view", "View order",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter order ID");
			return;
		}

		try {
			int orderId = Integer.parseInt(id);
			PhoenixOrder orderToSearch = orderManager.findByOrderId(orderId);

			tab.setSelectedIndex(2);
			orderArea.setText("");

			if (orderToSearch == null) {
				orderArea.setText("Order not found");
				return;
			}

			orderArea.append("ORDER\n");
			orderArea.append("============================================================\n\n");
			orderArea.append(orderToSearch.toString() + "\n");
			orderArea.setCaretPosition(0);

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Order ID must be a number");
		}
	}

	private void viewAllOrders() {
		tab.setSelectedIndex(2);
		refreshOrdersDisplay();
	}

	private void editOrder() {

		String id = JOptionPane.showInputDialog(frame, "Enter order ID to edit", "Edit order",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter order ID");
			return;
		}

		int orderId;
		try {
			orderId = Integer.parseInt(id);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Order ID must be a number");
			return;
		}

		PhoenixOrder existingOrder = orderManager.findByOrderId(orderId);
		if (existingOrder == null) {
			JOptionPane.showMessageDialog(frame, "Order not found");
			return;
		}

		ArrayList<PhoenixProduct> newProducts = new ArrayList<PhoenixProduct>();

		while (true) {

			String productName = JOptionPane.showInputDialog(frame, "Enter product name to add", "Edit order",
					JOptionPane.PLAIN_MESSAGE);

			if (productName == null)
				break;

			productName = productName.trim();
			if (productName.isEmpty()) {
				JOptionPane.showMessageDialog(frame, "Enter product name");
				continue;
			}

			PhoenixProduct productToSearch = productManager.findByProductName(productName);

			if (productToSearch == null) {
				JOptionPane.showMessageDialog(frame, "Product not found");
			} else {

				if (productToSearch.getQuantity() <= 0) {
					JOptionPane.showMessageDialog(frame, "That product has no stock");
					continue;
				}

				boolean alreadyInOrder = false;

				for (PhoenixProduct product : newProducts) {
					if (product.getProductName().equalsIgnoreCase(productToSearch.getProductName())) {
						alreadyInOrder = true;
						break;
					}
				}

				if (alreadyInOrder) {
					JOptionPane.showMessageDialog(frame, "Only one per order allowed");
				} else {
					newProducts.add(productToSearch);
					JOptionPane.showMessageDialog(frame, productToSearch.getProductName() + " added");
				}
			}

			int addAnother = JOptionPane.showConfirmDialog(frame, "Add another product?", "Edit order",
					JOptionPane.YES_NO_OPTION);

			if (addAnother != JOptionPane.YES_OPTION) {
				break;
			}
		}
		if (newProducts.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Cannot save an empty order");
			return;
		}

		boolean edited = orderManager.editOrder(orderId, newProducts);

		if (edited == false) {
			JOptionPane.showMessageDialog(frame, "Edit failed. Order could not be updated");
			return;
		}

		JOptionPane.showMessageDialog(frame, "Order updated successfully");

		tab.setSelectedIndex(2);
		refreshOrdersDisplay();
	}

	private void deleteOrder() {

		String id = JOptionPane.showInputDialog(frame, "Enter order ID to delete", "Delete order",
				JOptionPane.PLAIN_MESSAGE);

		if (id == null)
			return;

		id = id.trim();
		if (id.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Enter order ID");
			return;
		}

		try {

			int orderId = Integer.parseInt(id);

			int confirmDelete = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete this order?",
					"Delete order", JOptionPane.YES_NO_OPTION);

			if (confirmDelete != JOptionPane.YES_OPTION)
				return;

			boolean orderToDelete = orderManager.deleteByOrderId(orderId);

			if (orderToDelete == false) {
				JOptionPane.showMessageDialog(frame, "Order not found");
				return;
			}

			JOptionPane.showMessageDialog(frame, "Order deleted successfully");

			tab.setSelectedIndex(2);
			refreshOrdersDisplay();

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Order ID must be a number");
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == addProductButton) {
			addProduct();

		} else if (e.getSource() == viewProductButton) {
			viewProduct();

		} else if (e.getSource() == viewAllProductsButton) {
			viewAllProducts();

		} else if (e.getSource() == editProductButton) {
			editProduct();

		} else if (e.getSource() == deleteProductButton) {
			deleteProduct();

		} else if (e.getSource() == addCustomerButton) {
			addCustomer();

		} else if (e.getSource() == viewCustomerButton) {
			viewCustomer();

		} else if (e.getSource() == viewAllCustomersButton) {
			viewAllCustomers();

		} else if (e.getSource() == editCustomerButton) {
			editCustomer();

		} else if (e.getSource() == deleteCustomerButton) {
			deleteCustomer();

		} else if (e.getSource() == addOrderButton) {
			addOrder();

		} else if (e.getSource() == viewOrderButton) {
			viewOrder();

		} else if (e.getSource() == viewAllOrdersButton) {
			viewAllOrders();

		} else if (e.getSource() == editOrderButton) {
			editOrder();

		} else if (e.getSource() == deleteOrderButton) {
			deleteOrder();

		} else if (e.getSource() == saveButton) {
			saveAll();

		}
	}
}
