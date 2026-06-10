// Student Number: 24805748
/**
 * Represents a product that has an associated brand and model Acts as a base
 * class for branded product types such as trainer and electrical products
 */
public class BrandedProduct extends PhoenixProduct {

	private String brand;
	private String model;

	public BrandedProduct(int productId, String productName, double buyPrice, double averageSellPrice, int quantity,
			String category, String condition, String brand, String model) {

		super(productId, productName, buyPrice, averageSellPrice, quantity, category, condition);

		this.brand = brand;
		this.model = model;
	}

	// Getters
	public String getBrand() {
		return brand;
	}

	public String getModel() {
		return model;
	}

	// Setters
	public void setBrand(String brand) {
		this.brand = brand;
	}

	public void setModel(String model) {
		this.model = model;
	}

	// Output methods
	@Override
	public String toString() {
		return super.toString() + "Brand          : " + brand + "\n" + "Model          : " + model + "\n";
	}

}
