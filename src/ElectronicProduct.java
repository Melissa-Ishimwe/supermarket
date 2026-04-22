public class ElectronicProduct extends InventoryManager {

    private int warrantyMonths;

    public ElectronicProduct(String productID, String productName, double price, int quantity,
                             String category, String supplierName, String storageLocation,
                             int warrantyMonths) {
        super(productID, productName, price, quantity, category, supplierName, storageLocation);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }

    @Override
    public double applyTax() {
        return getPrice() * 0.20;
    }

    @Override
    public boolean validateProduct() {
        return getPrice() > 0 && getQuantity() >= 0;
    }

    @Override
    public String getCategoryDescription() {
        return "Electronic Product";
    }

    @Override
    public String toString() {
        return super.toString() + ", Warranty: " + warrantyMonths + " months";
    }
}