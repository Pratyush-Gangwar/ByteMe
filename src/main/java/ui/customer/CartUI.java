package ui.customer;

import domain.menu.Availablity;
import domain.orders.Cart;
import domain.users.Customer;
import domain.menu.MenuItem;
import domain.orders.Order;
import logic.MenuManager;
import logic.OrderManager;
import utils.ReadUtils;

import java.util.Map;
import java.util.Scanner;

public class CartUI {
//    private static CartUI instance;

    private Cart cart;
    private final Customer customer;

    private final OrderManager orderManager;
    private final MenuManager menuManager;
    private final Scanner scanner;

    public CartUI(Customer customer, Scanner scanner) {
        this.orderManager = OrderManager.getInstance();
        this.menuManager = MenuManager.getInstance();
        this.scanner = scanner;
        this.customer = customer;
        this.cart = customer.getCart();
    }

    public void start() {
        while (true) {
            System.out.println();
            System.out.println("Cart");
            System.out.println("0. Exit");
            System.out.println("1. Add item");
            System.out.println("2. Modify quantities");
            System.out.println("3. Remove item");
            System.out.println("4. View total");
            System.out.println("5. Checkout");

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
                addItem();
            }

            else if (option == 2) {
                modifyQuantities();
            }

            else if (option == 3) {
                removeItem();
            }

            else if (option == 4) {
                viewTotal();
            }

            else if (option == 5) {
                checkout();
            }
        }
    }

    public void addItem() {
        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        if (menuItem.getAvailability() == Availablity.UNAVAILABLE) {
            System.out.println("Item unavailable");
            return;
        }

        System.out.print("Enter item quantity: ");
        int quantity;

        try {
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity");
            return;
        }

        if (quantity < 0) {
            System.out.println("Invalid quantity");
            return;
        }

        cart.addItem(menuItem, quantity);
    }

    private void modifyQuantities() {
        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        if (!cart.containsItem(menuItem)) {
            System.out.println("Item not added");
            return;
        }

        System.out.print("Enter item quantity: ");
        int quantity;

        try {
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity");
            return;
        }

        if (quantity < 0) {
            System.out.println("Invalid quantity");
            return;
        }

        cart.updateItemQuantity(menuItem, quantity);
    }

    private void removeItem() {
        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        if (!cart.containsItem(menuItem)) {
            System.out.println("Item not added");
            return;
        }

        cart.removeItem(menuItem);
    }

    private void viewTotal() {
        Map<MenuItem, Integer> cartItems = cart.getCartItems();
        if (cartItems.isEmpty()) {
            System.out.println("Empty order!");
            return;
        }

        for( MenuItem menuItem : cartItems.keySet()) {
            int quantity = cartItems.get(menuItem);
            System.out.println(menuItem + " Quantity: " + quantity);
        }

        System.out.println("TOTAL: " + cart.calculateTotal());
    }

    public void checkout() {
        Map<MenuItem, Integer> cartItems = cart.getCartItems();

        if (cartItems.isEmpty()) {
            System.out.println("Empty order!");
            return;
        }

        Order order = orderManager.placeOrder(cart);

        System.out.print("Enter special instructions (blank for empty): ");
        String specialInstructions = scanner.nextLine();
        order.setSpecialInstructions(specialInstructions);

        customer.emptyCart();
        this.cart = customer.getCart();

        System.out.println("Check out done!");
    }
}
