// Student Number: 24805748

/**
 * Launches the Phoenix Inventory System GUI.
 */
import javax.swing.JOptionPane;

public class MainGUI {

	public static void main(String[] args) {

		PhoenixProductManager productManager = new PhoenixProductManager();
		PhoenixCustomerManager customerManager = new PhoenixCustomerManager();
		PhoenixOrderManager orderManager = new PhoenixOrderManager(productManager, customerManager);

		try {
			productManager.loadProducts();
			customerManager.loadCustomers();
			orderManager.loadOrders();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage(), "Load error", JOptionPane.ERROR_MESSAGE);
		}
		PhoenixGUI gui = new PhoenixGUI(productManager, customerManager, orderManager);
		gui.buildGUI();
	}
}
