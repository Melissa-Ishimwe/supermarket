public class Order {

    private String orderID;
    private Product product;
    private int quantityPurchased;
    private double totalPrice;

    public Order(String orderID, Product product, int quantity) {
        this.orderID = orderID;
        this.product = product;
        this.quantityPurchased = quantity;
        calculateTotalPrice();
    }

    public void calculateTotalPrice() {
        totalPrice = product.getPrice() * quantityPurchased;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderID +
               ", Total Price: " + totalPrice;
    }
}