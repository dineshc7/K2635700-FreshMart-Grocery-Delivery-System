package com.k2635700.freshmart.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.k2635700.freshmart.builder.K2635700_FreshMartOrderBuilder;
import com.k2635700.freshmart.models.K2635700_Customer;
import com.k2635700.freshmart.models.K2635700_Order;
import com.k2635700.freshmart.models.K2635700_Product;
import com.k2635700.freshmart.observer.K2635700_CustomerObserver;
import com.k2635700.freshmart.services.K2635700_CustomerManager;
import com.k2635700.freshmart.services.K2635700_InventoryManager;
import com.k2635700.freshmart.services.K2635700_OrderManager;
import com.k2635700.freshmart.services.K2635700_InvoiceService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        K2635700_InventoryManager inventory =
                new K2635700_InventoryManager();

        K2635700_CustomerManager customerManager =
                new K2635700_CustomerManager();

        K2635700_OrderManager orderManager =
                new K2635700_OrderManager();

        K2635700_InvoiceService invoiceService =
        new K2635700_InvoiceService();

        // Sample Products

        inventory.addProduct(
                new K2635700_Product(
                        "P001",
                        "Carrot",
                        "Vegetables",
                        250,
                        100,
                        "In Stock"));

        inventory.addProduct(
                new K2635700_Product(
                        "P002",
                        "Milk",
                        "Dairy",
                        400,
                        50,
                        "In Stock"));

        boolean running = true;

        while (running) {

            System.out.println("\n==============================");
            System.out.println(" FreshMart Grocery System");
            System.out.println("==============================");

            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");

            System.out.print("Select Option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                System.out.println("\n--- Admin Menu ---");

                System.out.println("1. View Products");
                System.out.println("2. Add Product");
                System.out.println("3. Remove Product");
                System.out.println("4. Update Stock");

                System.out.print(
                        "Select Option: ");

                int adminChoice =
                        scanner.nextInt();

                switch (adminChoice) {

                        case 1:

                        System.out.println(
                                "\nAvailable Products");

                        inventory.displayProducts();

                        break;

                        case 2:

                        scanner.nextLine();

                        System.out.print(
                                "Product ID: ");
                        String newId =
                                scanner.nextLine();

                        System.out.print(
                                "Product Name: ");
                        String newName =
                                scanner.nextLine();

                        System.out.print(
                                "Category: ");
                        String newCategory =
                                scanner.nextLine();

                        System.out.print(
                                "Unit Price: ");
                        double newPrice =
                                scanner.nextDouble();

                        System.out.print(
                                "Stock Quantity: ");
                        int newQty =
                                scanner.nextInt();

                        scanner.nextLine();

                        System.out.print(
                                "Stock Status: ");
                        String stockStatus =
                                scanner.nextLine();

                        inventory.addProduct(
                                new K2635700_Product(
                                        newId,
                                        newName,
                                        newCategory,
                                        newPrice,
                                        newQty,
                                        stockStatus));

                        System.out.println(
                                "Product Added Successfully");

                        break;

                        case 3:

                        scanner.nextLine();

                        System.out.print(
                                "Enter Product ID: ");

                        String removeId =
                                scanner.nextLine();

                        inventory.removeProduct(
                                removeId);

                        System.out.println(
                                "Product Removed");

                        break;

                        case 4:

                        scanner.nextLine();

                        System.out.print(
                                "Product ID: ");

                        String updateId =
                                scanner.nextLine();

                        K2635700_Product product =
                                inventory.searchById(
                                        updateId);

                        if (product == null) {

                                System.out.println(
                                        "Product Not Found");

                                break;
                        }

                        System.out.print(
                                "New Stock Quantity: ");

                        int stockQty =
                                scanner.nextInt();

                        scanner.nextLine();

                        System.out.print(
                                "New Stock Status: ");

                        String status =
                                scanner.nextLine();

                        product.setStockQuantity(
                                stockQty);

                        product.setStockStatus(
                                status);

                        System.out.println(
                                "Stock Updated");

                        break;

                        default:

                        System.out.println(
                                "Invalid Admin Option");
                }

                break;

                case 2:

                    System.out.println("\n--- Customer Menu ---");

                    System.out.println("1. Register Customer");
                    System.out.println("2. Browse Products");
                    System.out.println("3. Search Product By ID");
                    System.out.println("4. Place Delivery Order");
                    System.out.println("5. View Orders");
                    System.out.println("6. Generate Invoice");
                    System.out.println("7. Cancel Order");
                    System.out.println("8. Advance Order Status");

                    System.out.print("Select Option: ");

                    int customerChoice =
                            scanner.nextInt();

                    switch (customerChoice) {

                        case 1:

                            scanner.nextLine();

                            System.out.print("NIC: ");
                            String nic =
                                    scanner.nextLine();

                            System.out.print("Full Name: ");
                            String name =
                                    scanner.nextLine();

                            System.out.print("Contact Number: ");
                            String contact =
                                    scanner.nextLine();

                            System.out.print("Address: ");
                            String address =
                                    scanner.nextLine();

                            System.out.print("Email: ");
                            String email =
                                    scanner.nextLine();

                            K2635700_Customer customer =
                                    new K2635700_Customer(
                                            nic,
                                            name,
                                            contact,
                                            address,
                                            email);

                            customerManager
                                    .registerCustomer(customer);

                            System.out.println(
                                    "\nCustomer Registered Successfully!");

                            break;

                        case 2:

                            System.out.println(
                                    "\nAvailable Products");

                            inventory.displayProducts();

                            break;

                        case 3:

                            scanner.nextLine();

                            System.out.print(
                                    "Enter Product ID: ");

                            String productId =
                                    scanner.nextLine();

                            K2635700_Product foundProduct =
                                    inventory.searchById(
                                            productId);

                            if (foundProduct != null) {

                                System.out.println(
                                        "\nProduct Found:");

                                System.out.println(
                                        foundProduct);

                            } else {

                                System.out.println(
                                        "Product Not Found");
                            }

                            break;

                        case 4:

                            scanner.nextLine();

                            System.out.print(
                                    "Customer NIC: ");

                            String customerNic =
                                    scanner.nextLine();

                            K2635700_Customer foundCustomer =
                                    customerManager.getCustomer(
                                            customerNic);

                            if (foundCustomer == null) {

                                System.out.println(
                                        "Customer Not Found");

                                break;
                            }

                            System.out.print(
                                    "Product ID: ");

                            String selectedProductId =
                                    scanner.nextLine();

                            K2635700_Product selectedProduct =
                                    inventory.searchById(
                                            selectedProductId);

                            if (selectedProduct == null) {

                                System.out.println(
                                        "Product Not Found");

                                break;
                            }

                            System.out.print(
                                    "Quantity: ");

                            int quantity =
                                    scanner.nextInt();

                            System.out.print(
                                    "Delivery Days From Today: ");

                            int deliveryDays =
                                    scanner.nextInt();

                            scanner.nextLine();

                            System.out.print(
                                    "Time Slot: ");

                            String slot =
                                    scanner.nextLine();

                            try {

                                K2635700_Order order =
                                        new K2635700_FreshMartOrderBuilder()

                                                .setCustomer(
                                                        foundCustomer)

                                                .addProduct(
                                                        selectedProduct,
                                                        quantity)

                                                .setDeliveryDate(
                                                        LocalDate.now()
                                                                .plusDays(
                                                                        deliveryDays))

                                                .setTimeSlot(
                                                        slot)

                                                .build();

                                K2635700_CustomerObserver observer =
                                        new K2635700_CustomerObserver(
                                                foundCustomer.getFullName());

                                order.getSubject()
                                        .attach(observer);

                                orderManager.addOrder(
                                        order);

                                System.out.println(
                                        "\nOrder Created Successfully");

                                System.out.println(
                                        "Order ID: "
                                                + order.getOrderId());

                                System.out.println(
                                        "Current Status: "
                                                + order.getState()
                                                        .getStatus());

                            } catch (Exception ex) {

                                System.out.println(
                                        ex.getMessage());
                            }

                            break;

                        case 5:

                            orderManager.displayOrders();

                            break;
                        case 6:

                        if(orderManager
                                .getOrders()
                                .isEmpty()) {

                                System.out.println(
                                        "No Orders Found");

                                break;
                        }

                        invoiceService.generateInvoice(

                                orderManager
                                        .getOrders()
                                        .get(0));

                        break;

                        case 7:
                                scanner.nextLine();

                                System.out.print(
                                        "Enter Order ID: ");

                                String cancelOrderId =
                                        scanner.nextLine();

                                K2635700_Order cancelOrder =
                                        orderManager.findOrder(
                                                cancelOrderId);

                                if (cancelOrder == null) {

                                        System.out.println(
                                                "Order Not Found");

                                        break;
                                }

                                cancelOrder.cancelOrder();

                                break;

                        case 8:

                        scanner.nextLine();

                        System.out.print(
                                "Enter Order ID: ");

                        String statusOrderId =
                                scanner.nextLine();

                        K2635700_Order statusOrder =
                                orderManager.findOrder(
                                        statusOrderId);

                        if (statusOrder == null) {

                                System.out.println(
                                        "Order Not Found");

                                break;
                        }

                        statusOrder.nextState();

                        break;
                        
                            default:

                            System.out.println(
                                    "Invalid Customer Option");
                    }

                    break;

                case 3:

                    running = false;

                    System.out.println(
                            "System Closing...");

                    break;

                default:

                    System.out.println(
                            "Invalid Option");
            }
        }

        scanner.close();
    }
}