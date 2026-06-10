// Student Number: 24805748
/**
 * Represents a product stored in the system Holds core product details shared
 * by all product types
 */
public class PhoenixProduct {

	private int productId;
	private String productName;
	private double buyPrice;
	private double averageSellPrice;
	private int quantity;
	private String category;
	private String condition;

	public PhoenixProduct(int productId, String productName, double buyPrice, double averageSellPrice, int quantity,
			String category, String condition) {

		this.productId = productId;
		this.productName = productName;
		this.buyPrice = buyPrice;
		this.averageSellPrice = averageSellPrice;
		this.quantity = quantity;
		this.category = category;
		this.condition = condition;
	}

	// Getters
	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public double getBuyPrice() {
		return buyPrice;
	}

	public double getAverageSellPrice() {
		return averageSellPrice;
	}

	public int getQuantity() {
		return quantity;
	}

	public String getCategory() {
		return category;
	}

	public String getCondition() {
		return condition;
	}

	// Setters
	public void setProductId(int productId) {
		this.productId = productId;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public void setBuyPrice(double buyPrice) {
		this.buyPrice = buyPrice;
	}

	public void setAverageSellPrice(double averageSellPrice) {
		this.averageSellPrice = averageSellPrice;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	// Other methods
	public void adjustQuantity(int amount) {
		this.quantity = this.quantity - amount;
	}

	// Output methods
	@Override
	public String toString() {
		return "ID             : " + productId + "\n" + "Name           : " + productName + "\n" + "Buy price      : £"
				+ String.format("%.2f", buyPrice) + "\n" + "Sell price     : £"
				+ String.format("%.2f", averageSellPrice) + "\n" + "Quantity       : " + quantity + "\n"
				+ "Category       : " + category + "\n" + "Condition      : " + condition + "\n";
	}
}
