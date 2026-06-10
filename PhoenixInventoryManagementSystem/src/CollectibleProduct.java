// Student Number: 24805748
/**
 * Represents a collectible product with edition and authentication information
 */
public class CollectibleProduct extends PhoenixProduct {

	private String edition;
	private int editionSize;
	private int releaseYear;
	private boolean authenticated;
	private boolean boxed;
	private String notes;

	public CollectibleProduct(int productId, String productName, double buyPrice, double averageSellPrice, int quantity,
			String category, String condition, String edition, int editionSize, int releaseYear, boolean authenticated,
			boolean boxed, String notes) {

		super(productId, productName, buyPrice, averageSellPrice, quantity, category, condition);

		this.edition = edition;
		this.editionSize = editionSize;
		this.releaseYear = releaseYear;
		this.authenticated = authenticated;
		this.boxed = boxed;
		this.notes = notes;
	}

	// Getters
	public String getEdition() {
		return edition;
	}

	public int getEditionSize() {
		return editionSize;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	public boolean isAuthenticated() {
		return authenticated;
	}

	public boolean isBoxed() {
		return boxed;
	}

	public String getNotes() {
		return notes;
	}

	// Setters
	public void setAuthenticated(boolean authenticated) {
		this.authenticated = authenticated;
	}

	public void setBoxed(boolean boxed) {
		this.boxed = boxed;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	// Output methods
	@Override
	public String toString() {
		return super.toString() + "Edition        : " + edition + "\n" + "Edition size   : " + editionSize + "\n"
				+ "Release year   : " + releaseYear + "\n" + "Auth.          : " + (authenticated ? "Yes" : "No") + "\n"
				+ "Boxed          : " + (boxed ? "Yes" : "No") + "\n" + "Notes          : " + notes + "\n";
	}

}
