package models;



import java.util.ArrayList;

public class Warehouse {

    private int warehouseId;
    private String warehouseName;
    private String location;
    private ArrayList<Product> products;

    public Warehouse() {
        products = new ArrayList<>();
    }

    public Warehouse(int warehouseId, String warehouseName, String location) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.location = location;
        this.products = new ArrayList<>();
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayWarehouse() {

        System.out.println("\n========== Warehouse ==========");
        System.out.println("ID       : " + warehouseId);
        System.out.println("Name     : " + warehouseName);
        System.out.println("Location : " + location);

        System.out.println("\nProducts:");

        for (Product p : products) {
            p.displayProduct();
        }
    }
}