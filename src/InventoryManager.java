public class InventoryManager extends Product implements Sellable {

   private String supplierName;
    private String storageLocation;

    public InventoryManager() {}

    public InventoryManager(String productID, String productName, double price, int quantity,
                            String category, String supplierName, String storageLocation) {
        super(productID, productName, price, quantity, category);
        this.supplierName = supplierName;
        this.storageLocation = storageLocation;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.1;
    }

    @Override
    public double applyTax() {
        return getPrice() * 0.18;
    }

    @Override
    public boolean checkAvailability() {
        return getQuantity() > 0;
    }

    @Override
    public double calculateTotalValue() {
        return getPrice() * getQuantity();
    }

    @Override
    public void updateStock(int quantity) {
        setQuantity(getQuantity() + quantity);
    }

    @Override
    public boolean validateProduct() {
        return getPrice() > 0 && getQuantity() >= 0;
    }

    @Override
    public void generateReport() {
        System.out.println(toString());
    }

    @Override
    public String getCategoryDescription() {
        return "General Product";
    }

    @Override
    public void processSale(int quantity) {
        if (quantity <= getQuantity()) {
            setQuantity(getQuantity() - quantity);
        }
    }

    @Override
    public double calculateFinalPrice(int quantity) {
        return ((getPrice() * quantity) - calculateDiscount() + applyTax());
    }

    @Override
    public void printReceipt() {
        System.out.println("Receipt: " + toString());
    }
}










 