package domain.users;

import domain.orders.Cart;
import domain.orders.Order;
import domain.orders.Status;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Customer extends User {
    private final List<Order> orderHistory;
    private final List<Order> currentOrders;
    private boolean isVIP;
    private Cart cart;

    public Customer(String email, String password) {
        super(email, password);
        this.orderHistory = new ArrayList<>();
        this.currentOrders = new ArrayList<>();
        this.cart = new Cart(this);
        this.isVIP = false;
    }

    public void addCurrentOrder(Order order) {
        currentOrders.add(order);
    }

    public void removeCurrentOrder(Order order) {
        currentOrders.remove(order);
    }

    public void addOrderToHistory(Order order) {
        orderHistory.add(order);
    }

    public void emptyCart() {
        cart = new Cart(this);
    }

    public Cart getCart() {
        return cart;
    }

    public List<Order> getCurrentOrders() {
        return currentOrders;
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    public boolean isVIP() {
        return isVIP;
    }

    public void setVIP(boolean VIP) {
        isVIP = VIP;
    }


}
