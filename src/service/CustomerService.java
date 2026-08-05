package service;

import data.Store;
import model.CartItem;
import model.Customer;
import model.Product;

public class CustomerService {
	private int nextCustomerId = 3;
	private Customer c;
	public void registerCustomer(Customer customer) {
		Customer c=new Customer(nextCustomerId++,customer.getName(),customer.getEmail());
	    Store.customers.add(c);
	    System.out.println("Customer registered successfully.");
	}
	public Customer getCurrentCustomer() {
        return c;
    }
	public Customer findCustomerById(int id) {
        for (Customer c : Store.customers) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
	public void displayCustomers() {

	    if (Store.customers.isEmpty()) {
	        System.out.println("No customers registered.");
	        return;
	    }

	    for (Customer customer : Store.customers) {
	        System.out.println(customer);
	        System.out.println("-------------------");
	    }
	}
	
	public void addToCart(Customer customer, Product product, int quantity) {
        for (CartItem item : customer.getCart()) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        customer.getCart().add(new CartItem(product, quantity));
    }
	
	public double checkout(Customer c) {
        if (c == null || c.getCart().isEmpty()) {
            return 0.0;
        }

        double total = 0.0;
     
        for (CartItem item : c.getCart()) {
            if (item.getProduct().getStock() < item.getQuantity()) {
                System.out.println("Insufficient stock for " + item.getProduct().getName());
                return -1.0;
            }
        }

        
        for (CartItem item : c.getCart()) {
            Product p = item.getProduct();
            p.setStock(p.getStock() - item.getQuantity());
            total += item.getTotalPrice();
        }

        c.clearCart();
        return total;
    }
}
