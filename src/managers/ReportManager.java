package managers;

import dsa.MergeSort;
import models.Customer;
import models.Product;
import models.Shipment;

public class ReportManager {

    public void menu() {

        Shipment[] shipments = {

                new Shipment(103,
                        new Customer(1,"Rahul","","",""),
                        new Product(1,"TV","",0,1,5),
                        2,
                        "Hyderabad",
                        "Vizag",
                        "Delivered"),

                new Shipment(101,
                        new Customer(2,"Ravi","","",""),
                        new Product(2,"Laptop","",0,1,3),
                        5,
                        "Warangal",
                        "Hyderabad",
                        "Pending"),

                new Shipment(102,
                        new Customer(3,"Amit","","",""),
                        new Product(3,"Printer","",0,1,2),
                        1,
                        "Vijayawada",
                        "Vizag",
                        "Delivered")
        };

        MergeSort merge = new MergeSort();

        merge.sort(shipments,0,shipments.length-1);

        System.out.println("\n===== Shipment Report =====");

        for(Shipment s:shipments){

            s.displayShipment();
        }

    }

}