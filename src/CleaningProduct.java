public class CleaningProduct extends InventoryManager {

    private boolean ecoFriendly;

    public CleaningProduct(String id, String name, double price, int qty,
                           String category, String supplier, String location,
                           boolean ecoFriendly) {
        super(id, name, price, qty, category, supplier, location);
        this.ecoFriendly = ecoFriendly;
    }

    @Override
    public double calculateDiscount() {
        return ecoFriendly ? getPrice() * 0.20 : getPrice() * 0.10;
    }

    @Override
    public String getCategoryDescription() {
        return "Cleaning Product";
    }
}