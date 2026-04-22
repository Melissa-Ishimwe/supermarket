public class ProductFactory {

    public static InventoryManager createProduct(String category, String id, String name,
            double price, int qty) {

        switch (category.toLowerCase()) {
            case "food":
                return new FoodProduct(id, name, price, qty, category,
                        "Supplier", "Store", "2026");
            default:
                return new InventoryManager(id, name, price, qty,
                        category, "Supplier", "Store");
        }
    }
}