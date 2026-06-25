package models;

public class Shipment {
    private int shipmentId;
    private Customer customer;
    private Product product;
    private int quantity;
    private String source;
    private String destination;
    private String status;

    public Shipment() {
    }

    public Shipment(int shipmentId, Customer customer, Product product, int quantity, String source, String destination, String status) {
        this.shipmentId = shipmentId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.source = source;
        this.destination = destination;
        this.status = status;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayShipment() {
        System.out.println("\n========== Shipment ==========");
        System.out.println("Shipment ID : " + shipmentId);
        System.out.println("Customer    : " + customer.getCustomerName());
        System.out.println("Product     : " + product.getProductName());
        System.out.println("Quantity    : " + quantity);
        System.out.println("Route       : " + source + " -> " + destination);
        System.out.println("Status      : " + status);
    }

    public void printRow() {
        System.out.printf("| %-11d | %-15s | %-15s | %-8d | %-30s | %-10s |\n",
                shipmentId,
                customer != null ? customer.getCustomerName() : "N/A",
                product != null ? product.getProductName() : "N/A",
                quantity,
                source + " -> " + destination,
                status);
    }
}