package service;
import java.util.List;

import data.Store;
import model.Product;
public class ProductService {
public void displayProducts()
{
	if (Store.products.isEmpty()) {
        System.out.println("No products available.");
        return;
    }

    for (Product product : Store.products) {
        System.out.println("ID: " + product.getId());
        System.out.println("Name: " + product.getName());
        System.out.println("Price: Rs." + product.getPrice());
        System.out.println("Stock: " + product.getStock());
        System.out.println("------------------------");
//    	System.out.println(product);
    }
}
public Product findProductById(int id) {
    for (Product product : Store.products) {
        if (product.getId() == id) {
            return product;
        }
    }
    return null;
}
public List<Product> getAllProducts() {
    return Store.products;
}


}
