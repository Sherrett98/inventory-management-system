
// Student Number: 24805748
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/*
 * References:
 * JUnit 5 User Guide
 * https://junit.org/junit5/docs/current/user-guide/
 *
 * @DisplayName
 * https://junit.org/junit5/docs/current/user-guide/#writing-tests-display-names
 */

public class PhoenixOrderManagerTest {

	@Test
	@DisplayName("Tests that a valid order can be added successfully")
	void testAddOrder() {

		PhoenixCustomerManager customerManager = new PhoenixCustomerManager();
		PhoenixProductManager productManager = new PhoenixProductManager();
		PhoenixOrderManager orderManager = new PhoenixOrderManager(productManager, customerManager);

		customerManager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");
		PhoenixCustomer customer = customerManager.findByCustomerId(1);

		productManager.addProduct(new PhoenixProduct(0, "Test Product", 10.00, 20.00, 10, "General", "New"));

		PhoenixOrder order = new PhoenixOrder(1, customer);

		PhoenixProduct selectedProduct = productManager.findByProductName("Test Product");
		order.getProducts().add(selectedProduct);

		boolean addSuccessful = orderManager.addOrder(order);

		assertNotNull(customer);
		assertTrue(addSuccessful);
	}

	@Test
	@DisplayName("Tests that an order is rejected when there is insufficient stock")
	void testAddZeroStockProduct() {

		PhoenixCustomerManager customerManager = new PhoenixCustomerManager();
		PhoenixProductManager productManager = new PhoenixProductManager();
		PhoenixOrderManager orderManager = new PhoenixOrderManager(productManager, customerManager);

		customerManager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");
		PhoenixCustomer customer = customerManager.findByCustomerId(1);

		productManager.addProduct(new PhoenixProduct(0, "Test Product", 10.00, 20.00, 0, "General", "New"));

		PhoenixOrder order = new PhoenixOrder(1, customer);

		PhoenixProduct selectedProduct = productManager.findByProductName("Test Product");
		order.getProducts().add(selectedProduct);

		boolean addSuccessful = orderManager.addOrder(order);
		
		assertNotNull(customer);
		assertFalse(addSuccessful);
	}

	@Test
	@DisplayName("Tests that editing an order updates stock correctly when products are changed")
	void testEditOrderUpdatesStock() {

		PhoenixCustomerManager customerManager = new PhoenixCustomerManager();
		PhoenixProductManager productManager = new PhoenixProductManager();
		PhoenixOrderManager orderManager = new PhoenixOrderManager(productManager, customerManager);

		customerManager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");
		PhoenixCustomer customer = customerManager.findByCustomerId(1);

		productManager.addProduct(new PhoenixProduct(0, "Test Product X", 180.00, 200.00, 2, "General", "New"));
		productManager.addProduct(new PhoenixProduct(0, "Test Product Y", 10.00, 20.00, 10, "General", "New"));

		PhoenixOrder order = new PhoenixOrder(1, customer);
		order.getProducts().add(productManager.findByProductName("Test Product X"));

		orderManager.addOrder(order);

		// Stock levels after order creation, before edit.
		// Product X has been reduced by 1. Product Y remains unchanged.
		int stockXBeforeEdit = productManager.findByProductName("Test Product X").getQuantity();
		int stockYBeforeEdit = productManager.findByProductName("Test Product Y").getQuantity();

		ArrayList<PhoenixProduct> newProducts = new ArrayList<>();
		newProducts.add(productManager.findByProductName("Test Product Y"));

		// Order edited to replace Product X with Product Y.
		// Stock for Product X is restored and stock for Product Y is reduced by 1.
		boolean edited = orderManager.editOrder(1, newProducts);

		int stockXAfterEdit = productManager.findByProductName("Test Product X").getQuantity();
		int stockYAfterEdit = productManager.findByProductName("Test Product Y").getQuantity();

		assertNotNull(customer);
		assertTrue(edited);
		assertEquals(stockXBeforeEdit + 1, stockXAfterEdit);
		assertEquals(stockYBeforeEdit - 1, stockYAfterEdit);
	}

	@Test
	@DisplayName("Tests that deleting an order restores product stock")
	void testDeleteOrderRestoresStock() {

		PhoenixCustomerManager customerManager = new PhoenixCustomerManager();
		PhoenixProductManager productManager = new PhoenixProductManager();
		PhoenixOrderManager orderManager = new PhoenixOrderManager(productManager, customerManager);

		customerManager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");
		PhoenixCustomer customer = customerManager.findByCustomerId(1);

		productManager.addProduct(new PhoenixProduct(0, "Test Product", 10.00, 20.00, 5, "General", "New"));

		PhoenixOrder order = new PhoenixOrder(1, customer);
		order.getProducts().add(productManager.findByProductName("Test Product"));

		orderManager.addOrder(order);

		int stockAfterAdd = productManager.findByProductName("Test Product").getQuantity();

		boolean deleted = orderManager.deleteByOrderId(1);

		int stockAfterDelete = productManager.findByProductName("Test Product").getQuantity();
		
		assertNotNull(customer);
		assertTrue(deleted);
		assertEquals(stockAfterAdd + 1, stockAfterDelete);
	}

}
