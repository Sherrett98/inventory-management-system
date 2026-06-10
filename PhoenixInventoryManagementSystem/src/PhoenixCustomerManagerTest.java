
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

public class PhoenixCustomerManagerTest {

	@Test
	@DisplayName("Tests that a valid customer can be added successfully")

	void testAddCustomer() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		boolean addSucceeded = manager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");

		assertTrue(addSucceeded);
	}

	@Test
	@DisplayName("Tests that a customer with an invalid name is rejected")

	void testInvalidCustomerName() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		boolean addSucceeded = manager.addCustomer("", "123 Test Lane", "sam@test.com", "07969046871");

		assertFalse(addSucceeded);
	}

	@Test
	@DisplayName("Tests that a customer with an invalid email address is rejected")

	void testInvalidCustomerEmail() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		boolean addSucceeded = manager.addCustomer("Sam Herrett", "123 Test Lane", "samtest.com", "07969046871");

		assertFalse(addSucceeded);
	}

	@Test
	@DisplayName("Tests that a customer can be found by ID after being added")
	void testFindByCustomerId() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		manager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");

		PhoenixCustomer customerFound = manager.findByCustomerId(1);

		assertNotNull(customerFound);
		assertEquals("Sam Herrett", customerFound.getCustomerName());
	}

	@Test
	@DisplayName("Tests that all customers can be retrieved after being added")

	void testFindAllCustomers() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		manager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");
		manager.addCustomer("Steven Gerrard", "123 Anfield Way", "stevieg@gmail.com", "07539402485");

		ArrayList<PhoenixCustomer> viewAllCustomers = manager.getAllCustomers();

		assertEquals(2, viewAllCustomers.size());
	}

	@Test
	@DisplayName("Tests that an invalid edit does not modify existing customer details")

	void testInvalidEditCustomer() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		manager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");

		String oldName = manager.findByCustomerId(1).getCustomerName();

		boolean editSucceeded = manager.editCustomer(1, "", "123 Test Lane", "sam@test.com", "07969046871");

		assertFalse(editSucceeded);
		assertEquals(oldName, manager.findByCustomerId(1).getCustomerName());
	}

	@Test
	@DisplayName("Tests that a customer is deleted successfully")

	void testDeleteCustomer() {

		PhoenixCustomerManager manager = new PhoenixCustomerManager();

		manager.addCustomer("Sam Herrett", "123 Test Lane", "sam@test.com", "07969046871");

		boolean customerDeleted = manager.deleteByCustomerId(1);

		assertTrue(customerDeleted);
		assertNull(manager.findByCustomerId(1));

	}
}
