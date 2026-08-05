package data;

import java.util.ArrayList;
import java.util.List;

import model.Customer;
import model.Product;

public class Store{
	 

	 public static List<Product> products = new ArrayList<>();
	 public static List<Customer> customers = new ArrayList<>();
	 static {
	        // Seed Initial Products
	        products.add(new Product(1, "Laptop", 999.99, 5));
	        products.add(new Product(2, "Wireless Mouse", 24.99, 15));
	        products.add(new Product(3, "Mechanical Keyboard", 79.50, 8));
	        products.add(new Product(4, "Headphones", 149.99, 10));

	        // Seed default customers
	        Store.customers.add(new Customer(1, "Gayu", "gayu@gmail.com"));
	        Store.customers.add(new Customer(2, "Linga", "linga@gmail.com"));

	    }
}
