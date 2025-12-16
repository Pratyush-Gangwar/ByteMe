package domain.orders;

import domain.menu.Availablity;
import domain.menu.MenuItem;
import domain.users.Customer;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Cart implements Serializable {

    private Customer customer;
    private Map<MenuItem, Integer> cartItems;

    public Cart( Customer customer ) {
        this.cartItems = new HashMap<>();
        this.customer = customer;
    }

    public void addItem(MenuItem menuItem, int quantity) {
        if (menuItem.getAvailability() == Availablity.UNAVAILABLE) {
            return;
        }

        // once an item is put in the cart, changes to the name or price should not be reflected
        // so, we need to clone the item
        cartItems.put(menuItem.clone(), quantity);
    }

    public void updateItemQuantity(MenuItem menuItem, int quantity) {
        addItem(menuItem, quantity);
    }

    public void removeItem(MenuItem menuItem) {
        cartItems.remove(menuItem);
    }

    public boolean containsItem(MenuItem menuItem) {
        return cartItems.containsKey(menuItem);
    }

    public Map<MenuItem, Integer> getCartItems() {
        return cartItems;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double calculateTotal() {
        double total = 0;
        for( MenuItem menuItem : cartItems.keySet()) {
            int quantity = cartItems.get(menuItem);
            total += quantity * menuItem.getPrice();
        }

        return total;
    }


    public String toString() {
        String result = "";

        for(MenuItem menuItem : cartItems.keySet()) {
            int quantity = cartItems.get(menuItem);
            result += menuItem + " Quantity: " + quantity + "\n";
        }

        return result;
    }

}
