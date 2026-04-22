import java.util.Scanner;

public class SupermarketSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("   SUPERMARKET MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // ================= CUSTOMER =================
        System.out.print("Enter Customer ID: ");
        String customerID = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(customerID, customerName, phone);

        // ================= PRODUCT =================
        System.out.print("\nEnter product category: ");
        String category = sc.nextLine();

        System.out.print("Enter product name: ");
String name = sc.nextLine();

System.out.print("Enter price: ");
double price = sc.nextDouble();

System.out.print("Enter quantity: ");
int stock = sc.nextInt();

InventoryManager product =
        ProductFactory.createProduct(category, "P001", name, price, stock);
        // ================= QUANTITY =================
        System.out.print("Enter quantity to purchase: ");
        int qty = sc.nextInt();

        // ================= PROCESS SALE =================
        product.processSale(qty);

        Order order = new Order("O001", product, qty);

        // ================= OUTPUT =================
        System.out.println("\n======================================");
        System.out.println("              RECEIPT");
        System.out.println("======================================");

        System.out.println("\n--- CUSTOMER DETAILS ---");
        System.out.println(customer);

        System.out.println("\n--- PRODUCT DETAILS ---");
        System.out.println(product);   // ✅ FIXED

        System.out.println("\n--- ORDER DETAILS ---");
        System.out.println(order);

        System.out.println("\n--- TRANSACTION SUMMARY ---");
        System.out.println("Total Price: " + order.getTotalPrice());

        System.out.println("Remaining Stock: " + product.getQuantity()); // IMPORTANT

        System.out.println("\n======================================");
        System.out.println("        THANK YOU FOR SHOPPING!");
        System.out.println("======================================");

        sc.close();
    }
}