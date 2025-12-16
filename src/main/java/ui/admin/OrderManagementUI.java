package ui.admin;

import domain.orders.Order;
import domain.orders.Status;
import domain.users.Customer;
import logic.OrderManager;
import utils.ReadUtils;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class OrderManagementUI {
    private final OrderManager orderManager;
    private final Scanner scanner;

    private static OrderManagementUI instance;

    public static OrderManagementUI getInstance(OrderManager orderManager, Scanner scanner) {
        if ( OrderManagementUI.instance == null ) {
            OrderManagementUI.instance = new OrderManagementUI(orderManager, scanner);
        }

        return OrderManagementUI.instance;
    }

    private OrderManagementUI(OrderManager orderManager, Scanner scanner) {
        this.orderManager = orderManager;
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println();
            System.out.println("Order Management");
            System.out.println("0. Exit");
            System.out.println("1. View Pending Orders");
            System.out.println("2. Update Order Status");
            System.out.println("3. Process Refunds");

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
                viewPendingOrders();
            }

            else if (option == 2) {
                updateOrderStatus();
            }

            else if (option == 3) {
                System.out.println("Refunded!");
            }

        }
    }

    private Status readStatus() {
        Status status;

        try {
            status = Status.valueOf(scanner.nextLine());
        } catch (IllegalArgumentException e) {
            return null;
        }

        return status;
    }

    private void viewPendingOrders() {
        System.out.println();
        System.out.println("View Pending Orders");

        Queue<Order> pendingOrders = orderManager.getCurrentOrders();
        Queue<Order> pendingOrdersTemp = new PriorityQueue<>(pendingOrders);

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }

        while (!pendingOrdersTemp.isEmpty()) {
            System.out.println(pendingOrdersTemp.poll());
        }
    }

    private void updateOrderStatus() {
        System.out.println();
        System.out.println("Update Order Status");

        System.out.print("Enter Order ID: ");
        Order order = ReadUtils.readOrder(scanner, orderManager);
        if (order == null) {
            System.out.println("Invalid ID");
            return;
        }

        System.out.print("Enter status (" + Arrays.toString(Status.values()) + "): " );
        Status status = readStatus();
        if (status == null) {
            System.out.println("Invalid Status");
            return;
        }

        if (status == Status.DELIVERED) {
            orderManager.deliverOrder(order);
            System.out.println("Order has been delivered.");
            return;
        }

        else if (status == Status.DENIED) {
            orderManager.denyOrder(order);
            System.out.println("Order has been denied.");
            return;
        }

        else if (status == Status.CANCELLED) {
            orderManager.cancelOrder(order);
            System.out.println("Order has been cancelled");
            return;
        }

        order.setStatus(status);
    }
}
