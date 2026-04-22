public class Customer {

    private String customerID;
    private String customerName;
    private String phoneNumber;

    public Customer() {
    }

    public Customer(String id, String name, String phone) {
        this.customerID = id;
        this.customerName = name;
        this.phoneNumber = phone;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName + " (" + phoneNumber + ")";
    }
}