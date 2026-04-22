public class FoodProduct extends InventoryManager {

    private String expiryDate;

    public FoodProduct(String productID, String productName, double price, int quantity,
                       String category, String supplierName, String storageLocation,
                       String expiryDate) {
        super(productID, productName, price, quantity, category, supplierName, storageLocation);
        this.expiryDate = expiryDate;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.2;
    }

    @Override
    public String getCategoryDescription() {
        return "Food Item";
    }

    @Override
    public String toString() {
        return super.toString() + ", Expiry Date: " + expiryDate;
    }
}