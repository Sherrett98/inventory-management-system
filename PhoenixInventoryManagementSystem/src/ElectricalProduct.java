// Student Number: 24805748
/**
 * Represents an electrical product with electronic specific attributes
 */
public class ElectricalProduct extends BrandedProduct {

	private String serialNumber;
	private int warrantyMonths;
	private int storageGb;
	private String notes;

	public ElectricalProduct(int productId, String productName, double buyPrice, double averageSellPrice, int quantity,
			String category, String condition, String brand, String model, String serialNumber, int warrantyMonths,
			int storageGb, String notes) {

		super(productId, productName, buyPrice, averageSellPrice, quantity, category, condition, brand, model);

		this.serialNumber = serialNumber;
		this.warrantyMonths = warrantyMonths;
		this.storageGb = storageGb;
		this.notes = notes;
	}

	// Getters
	public String getSerialNumber() {
		return serialNumber;
	}

	public int getWarrantyMonths() {
		return warrantyMonths;
	}

	public int getStorageGb() {
		return storageGb;
	}

	public String getNotes() {
		return notes;
	}

	// Setters
	public void setStorageGb(int storageGb) {
		this.storageGb = storageGb;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	// Output methods
	@Override
	public String toString() {
		return super.toString() + "Serial no.     : " + serialNumber + "\n" + "Warranty       : " + warrantyMonths
				+ " mths\n" + "Storage        : " + storageGb + " GB\n" + "Notes          : " + notes + "\n";
	}

}
