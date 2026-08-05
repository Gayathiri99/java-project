package main;

import java.util.Scanner;
import data.Store;
import model.CartItem;
import model.Customer;
import model.Product;
import service.CustomerService;
import service.ProductService;

public class Main {

    private static final Scanner in = new Scanner(System.in);
    private static final ProductService productService = new ProductService();
    private static final CustomerService customerService = new CustomerService();

    public static void main(String[] args) {
        int choice = 0;
        int p_id;

        // FIXED: Loop condition updated to 8 (Exit choice)
        while (choice != 8) {
            System.out.println("\nPlease select an option:");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Register Customer");
            System.out.println("4. Display Customers");
            System.out.println("5. Add to Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Checkout");
            System.out.println("8. Exit");

            System.out.print("Choice: ");

            if (!in.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                in.next(); // Clear invalid token
                continue;
            }

            choice = in.nextInt();
            in.nextLine(); // Clear newline buffer

            switch (choice) {
                case 1:
                    productService.displayProducts();
                    break;

                case 2:
                    System.out.print("Enter the product ID: ");
                    p_id = in.nextInt();
                    in.nextLine(); // Clear buffer

                    Product product = productService.findProductById(p_id);
                    if (product != null) {
                        System.out.println("Product found:\n" + product);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter the customer name: ");
                    String c_name = in.nextLine();

                    System.out.print("Enter the customer email: ");
                    String c_email = in.nextLine();

                    // Dynamically generate auto-incrementing ID
                    int newId = Store.customers.size() + 1;
                    customerService.registerCustomer(new Customer(newId, c_name, c_email));
                    System.out.println("Customer registered successfully with ID: " + newId);
                    break;

                case 4:
                    customerService.displayCustomers();
                    break;

                case 5:
                    addToCart();
                    break;

                case 6:
                    viewCart();
                    break;

                case 7:
                    checkout();
                    break;

                case 8:
                    System.out.println("Thank you for using the application!");
                    break;

                default:
                    System.out.println("Please enter a valid option (1-8).");
            }
        }

        in.close();
    }


    private static Customer selectCustomerPrompt() {
        if (Store.customers.isEmpty()) {
            System.out.println("No customers registered yet. Please register first (Option 3).");
            return null;
        }
        
        System.out.print("Enter your Customer ID: ");
        int custId = in.nextInt();
        in.nextLine(); // Clear buffer

        Customer customer = customerService.findCustomerById(custId);
        if (customer == null) {
            System.out.println("Customer not found.");
        }
        return customer;
    }

    private static void addToCart() {
        Customer customer = selectCustomerPrompt();
        if (customer == null) return;

        productService.displayProducts();
        System.out.print("Enter Product ID to add: ");
        int pId = in.nextInt();
        System.out.print("Enter Quantity: ");
        int qty = in.nextInt();
        in.nextLine(); // Clear buffer

        Product product = productService.findProductById(pId);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        if (product.getStock() < qty) {
            System.out.println("Insufficient stock! Available: " + product.getStock());
            return;
        }

        customerService.addToCart(customer, product, qty);
        System.out.println("Item added to cart successfully!");
    }

    private static void viewCart() {
        Customer customer = selectCustomerPrompt();
        if (customer == null) return;

        System.out.println("\n--- Cart for " + customer.getName() + " ---");
        if (customer.getCart().isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        double total = 0;
        for (CartItem item : customer.getCart()) {
            System.out.println(item);
            total += item.getTotalPrice();
        }
        System.out.printf("Total Cart Value: Rs.%.2f\n", total);
    }

    private static void checkout() {
        Customer customer = selectCustomerPrompt();
        if (customer == null) return;

        if (customer.getCart().isEmpty()) {
            System.out.println("Cart is empty. Nothing to checkout.");
            return;
        }

        double total = customerService.checkout(customer);
        if (total > 0) {
            System.out.printf("Checkout complete! Total paid: Rs.%.2f\n", total);
        } else {
            System.out.println("Checkout failed due to stock issues.");
        }
    }
}