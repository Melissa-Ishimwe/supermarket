public abstract class Product {
    private String productID;
    private String productName;
    private double price;
    private int quantity;
    private String category;

    public Product() {}

    public Product(String productID, String productName, double price, int quantity, String category) {
        this.productID = productID;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public String getProductID() { return productID; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Product [productID=" + productID + ", productName=" + productName +
                ", price=" + price + ", quantity=" + quantity + ", category=" + category + "]";
    }

    public abstract double calculateDiscount();
    public abstract double applyTax();
    public abstract boolean checkAvailability();
    public abstract double calculateTotalValue();
    public abstract void updateStock(int quantity);
    public abstract boolean validateProduct();
    public abstract void generateReport();
    public abstract String getCategoryDescription();
}