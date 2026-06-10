// Student Number: 24805748
/**
 * Represents a trainer product with trainer specific attributes
 */
public class TrainerProduct extends BrandedProduct {

	private String colour;
	private String size;
	private int releaseYear;
	private boolean boxIncluded;
	private boolean deadstock;

	public TrainerProduct(int productId, String productName, double buyPrice, double averageSellPrice, int quantity,
			String category, String condition, String brand, String model, String colour, String size, int releaseYear,
			boolean boxIncluded, boolean deadstock) {

		super(productId, productName, buyPrice, averageSellPrice, quantity, category, condition, brand, model);

		this.colour = colour;
		this.size = size;
		this.releaseYear = releaseYear;
		this.boxIncluded = boxIncluded;
		this.deadstock = deadstock;
	}

	// Getters
	public String getColour() {
		return colour;
	}

	public String getSize() {
		return size;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	public boolean isBoxIncluded() {
		return boxIncluded;
	}

	public boolean isDeadstock() {
		return deadstock;
	}

	// Setters
	public void setColour(String colour) {
		this.colour = colour;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public void setBoxIncluded(boolean boxIncluded) {
		this.boxIncluded = boxIncluded;
	}

	// Output methods
	@Override
	public String toString() {
		return super.toString() + "Colour         : " + colour + "\n" + "Size           : " + size + "\n"
				+ "Release year   : " + releaseYear + "\n" + "Box inc.       : " + (boxIncluded ? "Yes" : "No") + "\n"
				+ "Deadstock      : " + (deadstock ? "Yes" : "No") + "\n";
	}

}
