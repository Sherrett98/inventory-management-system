
// Student Number: 24805748
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PhoenixProductManagerTest {

	/*
	 * References: JUnit 5 User Guide
	 * https://junit.org/junit5/docs/current/user-guide/
	 *
	 *
	 * @DisplayName
	 * https://junit.org/junit5/docs/current/user-guide/#writing-tests-display-names
	 */

	@Test
	@DisplayName("Tests that a valid product can be added successfully")

	void testAddProduct() {

		PhoenixProductManager manager = new PhoenixProductManager();

		PhoenixProduct product = new PhoenixProduct(0, "Test Product", 2.00, 5.00, 57, "Test Category", "Used");

		boolean addSucceeded = manager.addProduct(product);

		assertTrue(addSucceeded);
	}

	@Test
	@DisplayName("Tests that a product with an invalid buy price is rejected")

	void testAddProductInvalidBuyPrice() {

		PhoenixProductManager manager = new PhoenixProductManager();

		PhoenixProduct product = new PhoenixProduct(0, "Test Product", -2.00, 5.00, 57, "Test Category", "Used");

		boolean addSucceeded = manager.addProduct(product);

		assertFalse(addSucceeded);
	}

	@Test
	@DisplayName("Tests that a product with an invalid date is rejected")

	void testAddProductInvalidDate() {

		PhoenixProductManager manager = new PhoenixProductManager();

		PhoenixProduct product = new TrainerProduct(0, "Salomon XT-6 Black", 90.00, 160.00, 3, "Trainer", "New",
				"Salomon", "XT-6 Black", "Black", "UK 10", 1943, true, false);

		boolean addSucceeded = manager.addProduct(product);

		assertFalse(addSucceeded);
	}

	@Test
	@DisplayName("Tests that a product can be found by name after being added")
	void testFindByProductName() {

		PhoenixProductManager manager = new PhoenixProductManager();

		PhoenixProduct product = new PhoenixProduct(0, "Test Product", 2.00, 5.00, 57, "Test Category", "Used");

		manager.addProduct(product);

		PhoenixProduct productFound = manager.findByProductName("Test Product");

		assertNotNull(productFound);
		assertEquals("Test Product", productFound.getProductName());
	}

	@Test
	@DisplayName("Tests that all products can be retrieved after being added")

	void testFindAllProducts() {

		PhoenixProductManager manager = new PhoenixProductManager();

		manager.addProduct(
				new PhoenixProduct(0, "Stussy Basic Logo Hoodie", 45.00, 90.00, 2, "Streetwear", "Like New"));

		manager.addProduct(
				new PhoenixProduct(0, "Levi's Type III Trucker Jacket", 50.00, 110.00, 1, "Outerwear", "Used"));

		ArrayList<PhoenixProduct> viewAllProducts = manager.getAllProducts();

		assertEquals(2, viewAllProducts.size());
	}

	@Test
	@DisplayName("Tests that an invalid edit does not modify existing product details")
	void testInvalidEditProductBaseFields() {

		PhoenixProductManager manager = new PhoenixProductManager();

		manager.addProduct(new PhoenixProduct(0, "Test Product", 2.00, 5.00, 57, "Test Category", "Used"));

		String oldName = manager.findByProductName("Test Product").getProductName();

		boolean editSucceeded = manager.editProductBaseFields("Test Product", "", 2.00, 5.00, 57, "Test Category",
				"Used");

		assertFalse(editSucceeded);
		assertEquals(oldName, manager.findByProductName("Test Product").getProductName());
	}

	@Test
	@DisplayName("Tests that a product is deleted successfully")
	void testDeleteProduct() {

		PhoenixProductManager manager = new PhoenixProductManager();

		manager.addProduct(
				new PhoenixProduct(0, "Stussy Basic Logo Hoodie", 45.00, 90.00, 2, "Streetwear", "Like New"));

		boolean deleted = manager.deleteByProductName("Stussy Basic Logo Hoodie");

		assertTrue(deleted);
		assertNull(manager.findByProductName("Stussy Basic Logo Hoodie"));
	}

}
