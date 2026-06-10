// Student Number: 24805748

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Manages product records in the system.
 *
 * Centralises product validation, editing, sorting, filtering and file
 * handling.
 *
 * Automatic ID generation is handled here to keep UI code simple and
 * consistent.
 */
public class PhoenixProductManager {

	private final ArrayList<PhoenixProduct> products = new ArrayList<>();
	private int nextProductId = 1;

	// Public methods

	/**
	 * Adds a product to the system.
	 *
	 * Assigns the next available product ID and validates the product before
	 * storing it.
	 *
	 * @param product product to be added
	 * @return true if the product was added, false if validation fails
	 */
	public boolean addProduct(PhoenixProduct product) {

		if (product == null) {
			return false;
		}

		// Uses the next available unique product ID.
		product.setProductId(nextProductId++);

		if (validateProduct(product) == false) {
			return false;
		}

		products.add(product);
		return true;
	}

	/**
	 * Finds a product by name.
	 *
	 * @param name name of the product to search for
	 * @return matching product, or null if not found
	 */
	public PhoenixProduct findByProductName(String name) {

		if (name == null) {
			return null;
		}

		for (PhoenixProduct product : products) {
			if (product.getProductName().equalsIgnoreCase(name.trim())) {
				return product;
			}
		}
		return null;
	}

	/**
	 * Deletes a product by name.
	 *
	 * @param name name of the product to delete
	 * @return true if deleted, false if not found
	 */
	public boolean deleteByProductName(String name) {

		PhoenixProduct product = findByProductName(name);

		if (product == null) {
			return false;
		}

		products.remove(product);
		return true;
	}

	/**
	 * Returns a copy of the product list to preserve encapsulation.
	 *
	 * @return copy of all products
	 */
	public ArrayList<PhoenixProduct> getAllProducts() {
		return new ArrayList<>(products);
	}

	// Edit methods

	/**
	 * Edits shared base fields for a product.
	 *
	 * Restores the original values if validation fails.
	 *
	 * @param searchName   existing product name to locate
	 * @param newName      updated product name
	 * @param newBuyPrice  updated buy price
	 * @param newSellPrice updated sell price
	 * @param newQuantity  updated stock quantity
	 * @param newCategory  updated category
	 * @param newCondition updated condition
	 * @return true if the edit succeeds, false if not found or validation fails
	 */
	public boolean editProductBaseFields(String searchName, String newName, double newBuyPrice, double newSellPrice,
			int newQuantity, String newCategory, String newCondition) {

		PhoenixProduct product = findByProductName(searchName);

		if (product == null) {
			return false;
		}

		String oldName = product.getProductName();
		double oldBuyPrice = product.getBuyPrice();
		double oldSellPrice = product.getAverageSellPrice();
		int oldQuantity = product.getQuantity();
		String oldCategory = product.getCategory();
		String oldCondition = product.getCondition();

		product.setProductName(newName);
		product.setBuyPrice(newBuyPrice);
		product.setAverageSellPrice(newSellPrice);
		product.setQuantity(newQuantity);
		product.setCategory(newCategory);
		product.setCondition(newCondition);

		if (validateProduct(product) == false) {
			product.setProductName(oldName);
			product.setBuyPrice(oldBuyPrice);
			product.setAverageSellPrice(oldSellPrice);
			product.setQuantity(oldQuantity);
			product.setCategory(oldCategory);
			product.setCondition(oldCondition);
			return false;
		}

		return true;
	}

	/**
	 * Edits a trainer product.
	 *
	 * Updates shared product fields and trainer specific attributes. Restores the
	 * original values if validation fails.
	 * 
	 * @return true if the edit succeeds, false if validation fails or the product
	 *         is not a trainer
	 */
	public boolean editTrainerProduct(String searchName, String newName, double newBuyPrice, double newSellPrice,
			int newQuantity, String newCategory, String newCondition, String newBrand, String newModel,
			String newColour, String newSize, boolean newBoxIncluded) {

		PhoenixProduct product = findByProductName(searchName);

		if (product instanceof TrainerProduct == false) {
			return false;
		}

		TrainerProduct trainer = (TrainerProduct) product;

		String oldName = product.getProductName();
		double oldBuyPrice = product.getBuyPrice();
		double oldSellPrice = product.getAverageSellPrice();
		int oldQuantity = product.getQuantity();
		String oldCategory = product.getCategory();
		String oldCondition = product.getCondition();

		String oldBrand = trainer.getBrand();
		String oldModel = trainer.getModel();
		String oldColour = trainer.getColour();
		String oldSize = trainer.getSize();
		boolean oldBoxIncluded = trainer.isBoxIncluded();

		product.setProductName(newName);
		product.setBuyPrice(newBuyPrice);
		product.setAverageSellPrice(newSellPrice);
		product.setQuantity(newQuantity);
		product.setCategory(newCategory);
		product.setCondition(newCondition);

		trainer.setBrand(newBrand);
		trainer.setModel(newModel);
		trainer.setColour(newColour);
		trainer.setSize(newSize);
		trainer.setBoxIncluded(newBoxIncluded);

		if (validateProduct(product) == false) {
			product.setProductName(oldName);
			product.setBuyPrice(oldBuyPrice);
			product.setAverageSellPrice(oldSellPrice);
			product.setQuantity(oldQuantity);
			product.setCategory(oldCategory);
			product.setCondition(oldCondition);

			trainer.setBrand(oldBrand);
			trainer.setModel(oldModel);
			trainer.setColour(oldColour);
			trainer.setSize(oldSize);
			trainer.setBoxIncluded(oldBoxIncluded);
			return false;
		}

		return true;
	}

	/**
	 * Edits an electrical product.
	 *
	 * Updates shared product fields and electrical specific attributes. Restores
	 * the original values if validation fails.
	 *
	 * @return true if the edit succeeds, false if validation fails or the product
	 *         is not electrical
	 */
	public boolean editElectricalProduct(String searchName, String newName, double newBuyPrice, double newSellPrice,
			int newQuantity, String newCategory, String newCondition, String newBrand, String newModel,
			int newStorageGb, String newNotes) {

		PhoenixProduct product = findByProductName(searchName);

		if (product instanceof ElectricalProduct == false) {
			return false;
		}

		ElectricalProduct electrical = (ElectricalProduct) product;

		String oldName = product.getProductName();
		double oldBuyPrice = product.getBuyPrice();
		double oldSellPrice = product.getAverageSellPrice();
		int oldQuantity = product.getQuantity();
		String oldCategory = product.getCategory();
		String oldCondition = product.getCondition();

		String oldBrand = electrical.getBrand();
		String oldModel = electrical.getModel();
		int oldStorageGb = electrical.getStorageGb();
		String oldNotes = electrical.getNotes();

		product.setProductName(newName);
		product.setBuyPrice(newBuyPrice);
		product.setAverageSellPrice(newSellPrice);
		product.setQuantity(newQuantity);
		product.setCategory(newCategory);
		product.setCondition(newCondition);

		electrical.setBrand(newBrand);
		electrical.setModel(newModel);
		electrical.setStorageGb(newStorageGb);
		electrical.setNotes(newNotes);

		if (validateProduct(product) == false) {
			product.setProductName(oldName);
			product.setBuyPrice(oldBuyPrice);
			product.setAverageSellPrice(oldSellPrice);
			product.setQuantity(oldQuantity);
			product.setCategory(oldCategory);
			product.setCondition(oldCondition);

			electrical.setBrand(oldBrand);
			electrical.setModel(oldModel);
			electrical.setStorageGb(oldStorageGb);
			electrical.setNotes(oldNotes);
			return false;
		}

		return true;
	}

	/**
	 * Edits a collectible product.
	 *
	 * Updates shared product fields and collectible specific attributes. Restores
	 * the original values if validation fails.
	 *
	 * @return true if the edit succeeds, false if validation fails or the product
	 *         is not collectible
	 */
	public boolean editCollectibleProduct(String searchName, String newName, double newBuyPrice, double newSellPrice,
			int newQuantity, String newCategory, String newCondition, boolean newAuthenticated, boolean newBoxed,
			String newNotes) {

		PhoenixProduct product = findByProductName(searchName);

		if (product instanceof CollectibleProduct == false) {
			return false;
		}

		CollectibleProduct collectible = (CollectibleProduct) product;

		String oldName = product.getProductName();
		double oldBuyPrice = product.getBuyPrice();
		double oldSellPrice = product.getAverageSellPrice();
		int oldQuantity = product.getQuantity();
		String oldCategory = product.getCategory();
		String oldCondition = product.getCondition();

		boolean oldAuthenticated = collectible.isAuthenticated();
		boolean oldBoxed = collectible.isBoxed();
		String oldNotes = collectible.getNotes();

		product.setProductName(newName);
		product.setBuyPrice(newBuyPrice);
		product.setAverageSellPrice(newSellPrice);
		product.setQuantity(newQuantity);
		product.setCategory(newCategory);
		product.setCondition(newCondition);

		collectible.setAuthenticated(newAuthenticated);
		collectible.setBoxed(newBoxed);
		collectible.setNotes(newNotes);

		if (validateProduct(product) == false) {
			product.setProductName(oldName);
			product.setBuyPrice(oldBuyPrice);
			product.setAverageSellPrice(oldSellPrice);
			product.setQuantity(oldQuantity);
			product.setCategory(oldCategory);
			product.setCondition(oldCondition);

			collectible.setAuthenticated(oldAuthenticated);
			collectible.setBoxed(oldBoxed);
			collectible.setNotes(oldNotes);
			return false;
		}

		return true;
	}

	// Sorting methods

	/**
	 * Sorts products alphabetically by product name.
	 */
	public void sortProductsByName() {

		Collections.sort(products, new Comparator<PhoenixProduct>() {

			public int compare(PhoenixProduct x, PhoenixProduct y) {
				return x.getProductName().compareToIgnoreCase(y.getProductName());
			}
		});
	}

	/**
	 * Sorts products by quantity in stock in ascending order.
	 */
	public void sortProductsByQuantity() {

		Collections.sort(products, new Comparator<PhoenixProduct>() {

			public int compare(PhoenixProduct x, PhoenixProduct y) {
				return Integer.compare(x.getQuantity(), y.getQuantity());
			}
		});
	}

	/**
	 * Sorts products by expected profit margin in descending order.
	 */
	public void sortProductsByProfitMargin() {

		Collections.sort(products, new Comparator<PhoenixProduct>() {

			public int compare(PhoenixProduct x, PhoenixProduct y) {

				double marginX = x.getAverageSellPrice() - x.getBuyPrice();
				double marginY = y.getAverageSellPrice() - y.getBuyPrice();

				return Double.compare(marginY, marginX);
			}
		});
	}

	// Filtering methods

	/**
	 * Filters products by product type.
	 *
	 * @param typeChoice product type selection
	 * @return list of products matching the selected type
	 */
	public ArrayList<PhoenixProduct> filterProductsByType(int typeChoice) {

		ArrayList<PhoenixProduct> results = new ArrayList<>();

		for (PhoenixProduct product : products) {

			if (typeChoice == 1) {
				// Base products
				if ((product instanceof TrainerProduct) == false && (product instanceof ElectricalProduct) == false
						&& (product instanceof CollectibleProduct) == false) {

					results.add(product);
				}
			} else if (typeChoice == 2) {
				// Trainer products
				if (product instanceof TrainerProduct) {
					results.add(product);
				}
			} else if (typeChoice == 3) {
				// Electrical products
				if (product instanceof ElectricalProduct) {
					results.add(product);
				}
			} else if (typeChoice == 4) {
				// Collectible products
				if (product instanceof CollectibleProduct) {
					results.add(product);
				}
			}
		}

		return results;
	}

	// File handling methods

	/**
	 * Saves all products to file.
	 *
	 * Products are written in a structured format for loading.
	 *
	 * @throws IOException if the file cannot be written
	 */
	public void saveProducts() throws IOException {

		try (FileWriter writer = new FileWriter("products.txt")) {

			for (PhoenixProduct product : products) {

				if (product instanceof TrainerProduct) {
					writer.write("Trainer\n");
				} else if (product instanceof ElectricalProduct) {
					writer.write("Electrical\n");
				} else if (product instanceof CollectibleProduct) {
					writer.write("Collectible\n");
				} else {
					writer.write("Base\n");
				}

				writer.write(product.getProductId() + "\n");
				writer.write(product.getProductName() + "\n");
				writer.write(product.getBuyPrice() + "\n");
				writer.write(product.getAverageSellPrice() + "\n");
				writer.write(product.getQuantity() + "\n");
				writer.write(product.getCategory() + "\n");
				writer.write(product.getCondition() + "\n");

				if (product instanceof BrandedProduct) {
					BrandedProduct brand = (BrandedProduct) product;
					writer.write(brand.getBrand() + "\n");
					writer.write(brand.getModel() + "\n");
				}
				if (product instanceof TrainerProduct) {
					TrainerProduct trainer = (TrainerProduct) product;
					writer.write(trainer.getColour() + "\n");
					writer.write(trainer.getSize() + "\n");
					writer.write(trainer.getReleaseYear() + "\n");
					writer.write(trainer.isBoxIncluded() + "\n");
					writer.write(trainer.isDeadstock() + "\n");
				}
				if (product instanceof ElectricalProduct) {
					ElectricalProduct electrical = (ElectricalProduct) product;
					writer.write(electrical.getSerialNumber() + "\n");
					writer.write(electrical.getWarrantyMonths() + "\n");
					writer.write(electrical.getStorageGb() + "\n");
					writer.write(electrical.getNotes() + "\n");
				}
				if (product instanceof CollectibleProduct) {
					CollectibleProduct collectible = (CollectibleProduct) product;
					writer.write(collectible.getEdition() + "\n");
					writer.write(collectible.getEditionSize() + "\n");
					writer.write(collectible.getReleaseYear() + "\n");
					writer.write(collectible.isAuthenticated() + "\n");
					writer.write(collectible.isBoxed() + "\n");
					writer.write(collectible.getNotes() + "\n");
				}
			}

		}
	}

	/**
	 * Loads products from file and updates nextProductId based on the largest ID
	 * found.
	 *
	 * @throws IOException if the file cannot be read or parsed
	 */
	public void loadProducts() throws IOException {

		int biggestId = 0;

		try (Scanner scanner = new Scanner(new FileReader("products.txt"))) {

			products.clear();

			while (scanner.hasNextLine()) {

				String type = scanner.nextLine();
				if (type.isEmpty()) {
					continue;
				}

				int productId = Integer.parseInt(scanner.nextLine().trim());
				if (productId > biggestId) {
					biggestId = productId;
				}

				String productName = scanner.nextLine();
				double buyPrice = Double.parseDouble(scanner.nextLine().trim());
				double averageSellPrice = Double.parseDouble(scanner.nextLine().trim());
				int quantity = Integer.parseInt(scanner.nextLine().trim());
				String category = scanner.nextLine();
				String condition = scanner.nextLine();

				PhoenixProduct product;

				if (type.equals("Trainer")) {
					String brand = scanner.nextLine();
					String model = scanner.nextLine();

					String colour = scanner.nextLine();
					String size = scanner.nextLine();
					int releaseYear = Integer.parseInt(scanner.nextLine().trim());
					boolean boxIncluded = Boolean.parseBoolean(scanner.nextLine().trim());
					boolean deadstock = Boolean.parseBoolean(scanner.nextLine().trim());

					product = new TrainerProduct(productId, productName, buyPrice, averageSellPrice, quantity, category,
							condition, brand, model, colour, size, releaseYear, boxIncluded, deadstock);

				} else if (type.equals("Electrical")) {
					String brand = scanner.nextLine();
					String model = scanner.nextLine();

					String serialNumber = scanner.nextLine();
					int warrantyMonths = Integer.parseInt(scanner.nextLine().trim());
					int storageGb = Integer.parseInt(scanner.nextLine().trim());
					String notes = scanner.nextLine();

					product = new ElectricalProduct(productId, productName, buyPrice, averageSellPrice, quantity,
							category, condition, brand, model, serialNumber, warrantyMonths, storageGb, notes);

				} else if (type.equals("Collectible")) {
					String edition = scanner.nextLine();
					int editionSize = Integer.parseInt(scanner.nextLine().trim());
					int releaseYear = Integer.parseInt(scanner.nextLine().trim());
					boolean authenticated = Boolean.parseBoolean(scanner.nextLine().trim());
					boolean boxed = Boolean.parseBoolean(scanner.nextLine().trim());
					String notes = scanner.nextLine();

					product = new CollectibleProduct(productId, productName, buyPrice, averageSellPrice, quantity,
							category, condition, edition, editionSize, releaseYear, authenticated, boxed, notes);

				} else {
					product = new PhoenixProduct(productId, productName, buyPrice, averageSellPrice, quantity, category,
							condition);
				}

				products.add(product);
			}

			nextProductId = biggestId + 1;

		} catch (FileNotFoundException exceptionOnLoad) {
			// First run: no saved product file yet, so leave empty load list.

		} catch (Exception exceptionOnLoad) {
			throw new IOException("Error reading product file", exceptionOnLoad);
		}
	}

	// Validation methods

	/**
	 * Validates base product fields common to all products.
	 *
	 * @param product object to validate
	 * @return true if all base validation checks pass
	 */
	public boolean validateBaseProductFields(PhoenixProduct product) {

		if (product == null) {
			return false;
		}
		if (validateProductName(product) == false) {
			return false;
		}
		if (validateBuyPrice(product) == false) {
			return false;
		}
		if (validateAverageSellPrice(product) == false) {
			return false;
		}
		if (validateQuantity(product) == false) {
			return false;
		}
		if (validateCategory(product) == false) {
			return false;
		}
		if (validateCondition(product) == false) {
			return false;
		}

		return true;
	}

	/**
	 * Validates branded product fields.
	 *
	 * @param product object to validate
	 * @return true if brand and model are valid
	 */
	public boolean validateBrandedProduct(BrandedProduct product) {

		if (product == null) {
			return false;
		}
		if (validateBrand(product) == false) {
			return false;
		}
		if (validateModel(product) == false) {
			return false;
		}

		return true;
	}

	/**
	 * Validates trainer specific fields.
	 *
	 * @param product object to validate
	 * @return true if all trainer fields are valid
	 */
	public boolean validateTrainerProduct(TrainerProduct product) {

		if (product == null) {
			return false;
		}
		if (validateColour(product) == false) {
			return false;
		}
		if (validateSize(product) == false) {
			return false;
		}
		if (validateTrainerReleaseYear(product) == false) {
			return false;
		}

		return true;
	}

	/**
	 * Validates electrical product fields.
	 *
	 * @param product object to validate
	 * @return true if all electrical fields are valid
	 */
	public boolean validateElectricalProduct(ElectricalProduct product) {

		if (product == null) {
			return false;
		}
		if (validateSerialNumber(product) == false) {
			return false;
		}
		if (validateWarrantyMonths(product) == false) {
			return false;
		}
		if (validateStorageGb(product) == false) {
			return false;
		}

		return true;
	}

	/**
	 * Validates collectible product fields.
	 *
	 * @param product object to validate
	 * @return true if all collectible fields are valid
	 */
	public boolean validateCollectibleProduct(CollectibleProduct product) {

		if (product == null) {
			return false;
		}
		if (validateEdition(product) == false) {
			return false;
		}
		if (validateEditionSize(product) == false) {
			return false;
		}
		if (validateCollectibleReleaseYear(product) == false) {
			return false;
		}

		return true;
	}

	/**
	 * Runs all applicable validation checks based on product type.
	 *
	 * @param product object to validate
	 * @return true if the product passes all required validation
	 */
	public boolean validateProduct(PhoenixProduct product) {

		if (validateBaseProductFields(product) == false) {
			return false;
		}
		if (product instanceof BrandedProduct) {
			if (validateBrandedProduct((BrandedProduct) product) == false) {
				return false;
			}
		}
		if (product instanceof TrainerProduct) {
			if (validateTrainerProduct((TrainerProduct) product) == false) {
				return false;
			}
		}
		if (product instanceof ElectricalProduct) {
			if (validateElectricalProduct((ElectricalProduct) product) == false) {
				return false;
			}
		}
		if (product instanceof CollectibleProduct) {
			if (validateCollectibleProduct((CollectibleProduct) product) == false) {
				return false;
			}
		}

		return true;
	}

	// Private helper validation methods

	private boolean validateProductName(PhoenixProduct product) {

		if (product.getProductName() == null) {
			return false;
		}

		String trimmedName = product.getProductName().trim();

		if (trimmedName.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateBuyPrice(PhoenixProduct product) {

		if (product.getBuyPrice() <= 0) {
			return false;
		}

		return true;
	}

	private boolean validateAverageSellPrice(PhoenixProduct product) {

		if (product.getAverageSellPrice() <= 0) {
			return false;
		}

		return true;
	}

	private boolean validateQuantity(PhoenixProduct product) {

		if (product.getQuantity() < 0) {
			return false;
		}

		return true;
	}

	private boolean validateCategory(PhoenixProduct product) {

		if (product.getCategory() == null) {
			return false;
		}

		String trimmedCategory = product.getCategory().trim();

		if (trimmedCategory.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateCondition(PhoenixProduct product) {

		if (product.getCondition() == null) {
			return false;
		}

		String trimmedCondition = product.getCondition().trim();

		if (trimmedCondition.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateBrand(BrandedProduct product) {

		if (product.getBrand() == null) {
			return false;
		}

		String trimmedBrand = product.getBrand().trim();

		if (trimmedBrand.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateModel(BrandedProduct product) {

		if (product.getModel() == null) {
			return false;
		}

		String trimmedModel = product.getModel().trim();

		if (trimmedModel.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateColour(TrainerProduct product) {

		if (product.getColour() == null) {
			return false;
		}

		String trimmedColour = product.getColour().trim();

		if (trimmedColour.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateSize(TrainerProduct product) {

		if (product.getSize() == null) {
			return false;
		}

		String trimmedSize = product.getSize().trim();

		if (trimmedSize.length() <= 0) {
			return false;
		}

		return true;
	}

	/**
	 * Ensures the release year falls within a sensible range to prevent invalid
	 * data.
	 */
	private boolean validateTrainerReleaseYear(TrainerProduct product) {

		if (product.getReleaseYear() < 1980) {
			return false;
		}

		LocalDate currentDate = LocalDate.now();

		if (product.getReleaseYear() > currentDate.getYear()) {
			return false;
		}

		return true;
	}

	private boolean validateSerialNumber(ElectricalProduct product) {

		if (product.getSerialNumber() == null) {
			return false;
		}

		String trimmedSerialNumber = product.getSerialNumber().trim();

		if (trimmedSerialNumber.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateWarrantyMonths(ElectricalProduct product) {

		if (product.getWarrantyMonths() < 0) {
			return false;
		}

		return true;
	}

	private boolean validateStorageGb(ElectricalProduct product) {

		if (product.getStorageGb() < 0) {
			return false;
		}

		return true;
	}

	private boolean validateEdition(CollectibleProduct product) {

		if (product.getEdition() == null) {
			return false;
		}

		String trimmedEdition = product.getEdition().trim();

		if (trimmedEdition.length() < 3) {
			return false;
		}

		return true;
	}

	private boolean validateEditionSize(CollectibleProduct product) {

		if (product.getEditionSize() < 0) {
			return false;
		}

		return true;
	}

	/**
	 * Ensures the release year falls within a sensible range to prevent invalid
	 * data.
	 */
	private boolean validateCollectibleReleaseYear(CollectibleProduct product) {

		if (product.getReleaseYear() < 1950) {
			return false;
		}

		LocalDate currentDate = LocalDate.now();

		if (product.getReleaseYear() > currentDate.getYear()) {
			return false;
		}

		return true;
	}
}
