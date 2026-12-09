package com.codtech.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InventoryControlApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Product> inventory = new ArrayList<>();
    private static int nextId = 1001;

    public static void main(String[] args) {
        addSampleProducts();

        System.out.println("====================================");
        System.out.println("       INVENTORY CONTROL SYSTEM");
        System.out.println("====================================");

        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> viewProducts();
                case 2 -> addProduct();
                case 3 -> updateStock();
                case 4 -> searchProduct();
                case 5 -> removeProduct();
                case 6 -> showLowStock();
                case 7 -> System.out.println("Thank you for using Inventory Control System!");
                default -> System.out.println("Invalid choice. Please select 1 to 7.");
            }
        } while (choice != 7);

        scanner.close();
    }

    private static void addSampleProducts() {
        inventory.add(new Product(nextId++, "Notebook", 50, 45.00));
        inventory.add(new Product(nextId++, "Pen", 100, 10.00));
        inventory.add(new Product(nextId++, "Pencil", 30, 5.00));
    }

    private static void showMenu() {
        System.out.println("\n-------------- MAIN MENU --------------");
        System.out.println("1. View all products");
        System.out.println("2. Add new product");
        System.out.println("3. Update product stock");
        System.out.println("4. Search product");
        System.out.println("5. Remove product");
        System.out.println("6. View low-stock products");
        System.out.println("7. Exit");
    }

    private static void viewProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        printHeader();
        for (Product product : inventory) {
            printProduct(product);
        }
    }

    private static void addProduct() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Product name cannot be empty.");
            return;
        }

        int quantity = readInt("Enter quantity: ");
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        double price = readDouble("Enter price: ");
        if (price < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }

        Product product = new Product(nextId++, name, quantity, price);
        inventory.add(product);
        System.out.println("Product added successfully. Product ID: " + product.id);
    }

    private static void updateStock() {
        int id = readInt("Enter product ID: ");
        Product product = findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int quantity = readInt("Enter new stock quantity: ");
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        product.quantity = quantity;
        System.out.println("Stock updated successfully.");
    }

    private static void searchProduct() {
        System.out.print("Enter product name to search: ");
        String name = scanner.nextLine().trim();

        boolean found = false;
        for (Product product : inventory) {
            if (product.name.equalsIgnoreCase(name)) {
                printHeader();
                printProduct(product);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    private static void removeProduct() {
        int id = readInt("Enter product ID to remove: ");
        Product product = findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        inventory.remove(product);
        System.out.println("Product removed successfully.");
    }

    private static void showLowStock() {
        int threshold = readInt("Enter low-stock threshold: ");
        if (threshold < 0) {
            System.out.println("Threshold cannot be negative.");
            return;
        }

        boolean found = false;
        for (Product product : inventory) {
            if (product.quantity <= threshold) {
                if (!found) {
                    printHeader();
                }
                printProduct(product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products are below or at this stock threshold.");
        }
    }

    private static Product findProduct(int id) {
        for (Product product : inventory) {
            if (product.id == id) {
                return product;
            }
        }
        return null;
    }

    private static void printHeader() {
        System.out.printf("%-12s %-22s %-12s %-12s%n",
                "Product ID", "Product Name", "Quantity", "Price");
        System.out.println("----------------------------------------------------------");
    }

    private static void printProduct(Product product) {
        System.out.printf("%-12d %-22s %-12d Rs. %-8.2f%n",
                product.id, product.name, product.quantity, product.price);
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static class Product {
        int id;
        String name;
        int quantity;
        double price;

        Product(int id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }
}
