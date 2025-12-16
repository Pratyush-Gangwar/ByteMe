package domain.orders;

import domain.menu.MenuItem;
import domain.users.Customer;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Order implements Serializable {
    private static int nextOrderID = 1;

    private final int orderID;
    private Status status;
    private Cart cart;
    private String specialInstructions;
    private LocalDateTime orderTime;

    public Order( Cart cart ) {
        this.orderID = Order.nextOrderID;
        Order.nextOrderID++;

        this.status = Status.RECEIVED;
        this.cart = cart;
        this.specialInstructions = "";
        this.orderTime = LocalDateTime.now();
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getOrderID() {
        return orderID;
    }

    public String toString() {
        String result = "";
        result += "Order ID: " + orderID + " Status: " + status + " Customer: " + cart.getCustomer().getEmail() +  "\n";
        result += "Special instructions: " + specialInstructions + "\n";
        result += cart.toString();
        return result;
    }

    public Cart getCart() {
        return cart;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }

    public Customer getCustomer() {
        return cart.getCustomer();
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(LocalDateTime orderTime) {
        this.orderTime = orderTime;
    }

    public static int getNextOrderID() {
        return nextOrderID;
    }

    public static void setNextOrderID(int nextOrderID) {
        Order.nextOrderID = nextOrderID;
    }
}
