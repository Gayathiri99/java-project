package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
	private int id;
    private String name;
    private String email;
    private List<CartItem> cart;

    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.cart = new ArrayList<>();
    }

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return "Customer \nID: " + id + "\nName: " + name + "\nEmail: " + email;
	}
public List<CartItem> getCart() { return cart; }
    
    public void clearCart() {
        this.cart.clear();
    }
}
