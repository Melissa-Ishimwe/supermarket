public class BeverageProduct extends InventoryManager {

    private String expiryDate;

    public BeverageProduct(String productID, String productName, double price, int quantity,
                           String category, String supplierName, String storageLocation,
                           String expiryDate) {
        super(productID, productName, price, quantity, category, supplierName, storageLocation);
        this.expiryDate = expiryDate;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.15;
    }

    @Override
    public boolean checkAvailability() {
        return getQuantity() > 0;
    }

    @Override
    public void generateReport() {
        System.out.println(toString());
    }

    @Override
    public String getCategoryDescription() {
        return "Beverage Product";
    }

    @Override
    public String toString() {
        return super.toString() + ", Expiry: " + expiryDate;
    }
}
