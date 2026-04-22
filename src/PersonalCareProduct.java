public class PersonalCareProduct extends InventoryManager {

    private String skinType;

    public PersonalCareProduct(String productID, String productName, double price, int quantity,
                               String category, String supplierName, String storageLocation,
                               String skinType) {
        super(productID, productName, price, quantity, category, supplierName, storageLocation);
        this.skinType = skinType;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.18;
    }

    @Override
    public void generateReport() {
        System.out.println("Personal Care Report: " + toString());
    }

    @Override
    public String getCategoryDescription() {
        return "Personal Care Product";
    }

    @Override
    public String toString() {
        return super.toString() + ", Skin Type: " + skinType;
    }
}
