package ui.admin;

import domain.menu.Availablity;
import domain.menu.MenuItem;
import domain.orders.Order;
import logic.MenuManager;
import utils.ReadUtils;

import java.util.Scanner;
import java.util.Set;

public class MenuManagementUI {
    private final MenuManager menuManager;
    private final Scanner scanner;

    private static MenuManagementUI instance;

    public static  MenuManagementUI getInstance(MenuManager menuManager, Scanner scanner) {
        if (MenuManagementUI.instance == null) {
            MenuManagementUI.instance = new MenuManagementUI(menuManager, scanner);
        }

        return MenuManagementUI.instance;
    }

    private MenuManagementUI(MenuManager menuManager, Scanner scanner) {
        this.menuManager = menuManager;

        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println();
            System.out.println("Menu Management");
            System.out.println("0. Exit");
            System.out.println("1. Add new item");
            System.out.println("2. Update existing item");
            System.out.println("3. Remove item");
            System.out.println("4. Modify prices");
            System.out.println("5. Update availability");
            System.out.println("6. View all items");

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
                updateItem();
            }

            else if (option == 3) {
                removeItem();
            }

            else if (option == 4) {
                modifyPrice();
            }

            else if (option == 5) {
                updateAvailability();
            }

            else if (option == 6) {
                viewAllItems();
            }
        }
    }

    private Availablity readAvailability() {
        Availablity availablity;

        try {
            availablity = Availablity.valueOf(scanner.nextLine());
        } catch (IllegalArgumentException e) {
            return null;
        }

        return availablity;
    }

    private void addItem() {

        System.out.println();
        System.out.println("Add Item");

        System.out.print("Enter item name: ");
        String name = scanner.nextLine();

        System.out.print("Enter item price: ");
        double price = ReadUtils.readPrice(scanner);
        if (price == -1) {
            System.out.println("Invalid price");
            return;
        }

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter availability (AVAILABLE/UNAVAILABLE): ");
        Availablity availablity = readAvailability();
        if (availablity == null) {
            System.out.println("Invalid availability");
            return;
        }


        MenuItem menuItem = new MenuItem(name, price, category, availablity);
        menuManager.addMenuItem(menuItem);
    }

    private void updateItem() {
        System.out.println();
        System.out.println("Update Item");

        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        System.out.print("Enter new name (leave blank for old name): ");
        String name = scanner.nextLine();

        if (!name.isEmpty()) {
            menuManager.updateItemName(menuItem, name);
        }

        System.out.print("Enter new category (leave blank for old category): ");
        String category = scanner.nextLine();

        if (!category.isEmpty()) {
            menuItem.setCategory(category);
        }
    }

    private void removeItem() {
        System.out.println();
        System.out.println("Remove Item");

        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        Set<Order> deniedOrders = menuManager.removeMenuItem(menuItem);
        if (deniedOrders.isEmpty()) {
            System.out.println("No orders denied.");
        }

        System.out.println("Denied orders: ");
        for(Order order : deniedOrders) {
            System.out.println(order);
        }
    }

    private void modifyPrice() {
        System.out.println();
        System.out.println("Modify Price");

        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        System.out.print("Enter new price: ");
        double price = ReadUtils.readPrice(scanner);
        if (price == -1) {
            System.out.println("Invalid price");
            return;
        }

        menuItem.setPrice(price);
    }

    private void updateAvailability() {
        System.out.println();
        System.out.println("Update Availability");

        System.out.print("Enter item ID: ");
        MenuItem menuItem = ReadUtils.readMenuItem(scanner, menuManager);
        if (menuItem == null) {
            System.out.println("Invalid ID");
            return;
        }

        System.out.print("Enter availability (AVAILABLE/UNAVAILABLE): ");
        Availablity availablity = readAvailability();
        if (availablity == null) {
            System.out.println("Invalid availability");
            return;
        }

        menuItem.setAvailability(availablity);
    }

    private void viewAllItems() {
        System.out.println("View all items");

        Set<MenuItem> menuItemSet = menuManager.getAllItems();
        if (menuItemSet.isEmpty()) {
            System.out.println("No Menu Items");
        }

        for(MenuItem menuItem : menuItemSet) {
            System.out.println(menuItem.toStringWithReviews());
        }


    }


}
