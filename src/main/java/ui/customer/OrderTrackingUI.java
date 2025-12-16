package ui.customer;

import domain.menu.MenuItem;
import domain.orders.Order;
import domain.orders.Status;
import domain.users.Customer;
import logic.MenuManager;
import logic.OrderManager;
import utils.ReadUtils;

import java.util.List;
import java.util.Scanner;

public class OrderTrackingUI {
    private final Customer customer;
    private final OrderManager orderManager;
    private final Scanner scanner;

    public OrderTrackingUI(Customer customer, OrderManager orderManager, Scanner scanner) {
        this.customer = customer;
        this.orderManager = orderManager;
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println();
            System.out.println("Order Tracking");
            System.out.println("0. Exit");
            System.out.println("1. View Order Status");
            System.out.println("2. Cancel Order");
            System.out.println("3. Order History");
            System.out.println("4. Reorder from history");
            System.out.println("5. Give review");

            System.out.print("Enter option: ");
            int option;
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option.");
                continue;
            }

            if (option == 0) {
                return;
            }

            else if (option == 1) {
                viewOrderStatus();
            }

            else if (option == 2) {
                cancelOrder();
            }

            else if (option == 3) {
                viewOrderHistory();
            }

            else if (option == 4) {
                reorder();
            }

            else if (option == 5) {
                giveReview();
            }

        }

    }

    private Order readPastOrder() {
        String idStr = scanner.nextLine();

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            return null;
        }

        Order order = orderManager.getPastOrderByID(id);
        if (order == null) {
            return null;
        }

        List<Order> orderHistory = customer.getOrderHistory();
        if (!orderHistory.contains(order)) {
            return null;
        }

        return order;
    }

    private void viewOrderStatus() {
        System.out.println();
        System.out.println("View Order Status");

        List<Order> orders = customer.getCurrentOrders();

        if (orders.isEmpty()) {
            System.out.println("No current orders");
            return;
        }

        for(Order order : orders) {
            System.out.println(order);
        }
    }

    private void cancelOrder() {
        System.out.println();
        System.out.println("Cancel Order");

        System.out.print("Enter Order ID: ");
        Order order = ReadUtils.readOrder(scanner, orderManager);
        if (order == null) {
            System.out.println("Invalid ID");
            return;
        }

        if (order.getStatus() != Status.RECEIVED) {
            System.out.println("Order has already been prepared/is delivering/has been delivered/has already been cancelled. You cannot cancel it now.");
            return;
        }

        orderManager.cancelOrder(order);
    }

    private void viewOrderHistory() {
        System.out.println();
        System.out.println("View Order History");

        List<Order> orderHistory = customer.getOrderHistory();
        if (orderHistory.isEmpty()) {
            System.out.println("No past orders.");
        }

        for(Order order : orderHistory) {
            System.out.println(order);
        }
    }

    private void reorder() {
        System.out.println();
        System.out.println("Reorder");

        System.out.print("Enter order ID: ");
        Order order = readPastOrder();
        if (order == null) {
            System.out.println("Invalid order ID");
            return;
        }

        orderManager.placeOrder(order.getCart());
    }

    private void giveReview() {
        System.out.println();
        System.out.println("Review");

        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, MenuManager.getInstance());
        if (menuItem == null) {
            System.out.println("Invalid Item.");
            return;
        }

        System.out.print("Enter review: ");
        String review = scanner.nextLine();
        menuItem.addReview(review);

    }



}
