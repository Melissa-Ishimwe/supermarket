public class ClothingProduct extends InventoryManager {

    private String size;

    public ClothingProduct(String productID, String productName, double price, int quantity,
                           String category, String supplierName, String storageLocation,
                           String size) {
        super(productID, productName, price, quantity, category, supplierName, storageLocation);
        this.size = size;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.25;
    }

    @Override
    public void updateStock(int quantity) {
        setQuantity(getQuantity() + quantity);
    }

    @Override
    public String getCategoryDescription() {
        return "Clothing Product";
    }

    @Override
    public String toString() {
        return super.toString() + ", Size: " + size;
    }
}