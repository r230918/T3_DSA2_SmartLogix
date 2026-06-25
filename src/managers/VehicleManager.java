package managers;

import dsa.ActivitySelection;
import dsa.Knapsack;
import models.Product;

import java.util.ArrayList;
import java.util.Scanner;

public class VehicleManager {

    private Scanner sc = new Scanner(System.in);

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Vehicle Management =====");

            System.out.println("1. Vehicle Scheduling");
            System.out.println("2. Cargo Optimization");
            System.out.println("3. Back");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    scheduleVehicles();
                    break;

                case 2:
                    optimizeCargo();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (true);
    }

    private void scheduleVehicles() {

        ArrayList<ActivitySelection.Activity> list = new ArrayList<>();

        list.add(new ActivitySelection.Activity("Truck A",9,11));
        list.add(new ActivitySelection.Activity("Truck B",10,12));
        list.add(new ActivitySelection.Activity("Truck C",11,13));
        list.add(new ActivitySelection.Activity("Truck D",13,15));

        ActivitySelection activity = new ActivitySelection();

        ArrayList<ActivitySelection.Activity> result =
                activity.selectActivities(list);

        System.out.println("\nSelected Vehicles");

        for(ActivitySelection.Activity a:result){

            System.out.println(a);
        }
    }

    private void optimizeCargo(){

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1,"Laptop","Electronics",60000,5,5));
        products.add(new Product(2,"TV","Electronics",35000,5,10));
        products.add(new Product(3,"Printer","Office",20000,5,7));

        Knapsack ks = new Knapsack();

        ArrayList<Product> selected =
                ks.selectProducts(products,15);

        System.out.println("\nProducts Loaded");

        for(Product p:selected){

            p.displayProduct();
        }

    }

}