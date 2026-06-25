package models;


public class Customer {

    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String email;
    private String address;

    public Customer() {
    }

    public Customer(int customerId, String customerName, String phoneNumber,
                    String email, String address) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void displayCustomer() {
        System.out.println("\n----- Customer Details -----");
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Name          : " + customerName);
        System.out.println("Phone         : " + phoneNumber);
        System.out.println("Email         : " + email);
        System.out.println("Address       : " + address);
    }

    @Override
    public String toString() {
        return customerId + "," + customerName + "," + phoneNumber + "," + email + "," + address;
    }
}