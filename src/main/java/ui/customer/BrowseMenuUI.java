package ui.customer;

import domain.menu.MenuItem;
import logic.MenuManager;
import utils.ReadUtils;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class BrowseMenuUI {
    private final MenuManager menuManager;
    private final Scanner scanner;

    private static BrowseMenuUI instance;

    public static BrowseMenuUI getInstance(MenuManager menuManager, Scanner scanner) {
        if (BrowseMenuUI.instance == null) {
            BrowseMenuUI.instance = new BrowseMenuUI(menuManager, scanner);
        }

        return BrowseMenuUI.instance;
    }

    private BrowseMenuUI(MenuManager menuManager, Scanner scanner) {
        this.menuManager = menuManager;
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println();
            System.out.println("Browse Menu");
            System.out.println("0. Exit");
            System.out.println("1. View All Items");
            System.out.println("2. Search by keyword");
            System.out.println("3. Filter by category");
            System.out.println("4. Sort by price");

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
                viewAllItems();
            }

            else if (option == 2) {
                searchByKeyword();
            }

            else if (option == 3) {
                filterByCategory();
            }

            else if (option == 4) {
                sortByPrice();
            }

        }
    }

    private void viewAllItems() {
        System.out.println();
        System.out.println("View All Items");
        Set<MenuItem> menuItems = menuManager.getAllItems();

        if (menuItems.isEmpty()) {
            System.out.println("No Menu Items.");
            return;
        }

        for(MenuItem menuItem : menuItems) {
            System.out.println(menuItem.toStringWithReviews());
        }
    }

    private void searchByKeyword() {
        System.out.println();
        System.out.println("Search by keyword");

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        Set<MenuItem> result = menuManager.getItemsByKeyword(name);
        if (result.isEmpty()) {
            System.out.println("No such item");
            return;
        }

        for(MenuItem menuItem : result) {
            System.out.println(menuItem.toStringWithReviews());
        }
    }

    private void filterByCategory() {
        System.out.println();
        System.out.println("Filter by category");

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        Set<MenuItem> result = menuManager.getItemsByCategory(category);
        if (result.isEmpty()) {
            System.out.println("No such items");
            return;
        }

        for(MenuItem menuItem : result) {
            System.out.println(menuItem.toStringWithReviews());
        }
    }

    private void sortByPrice() {
        System.out.print("Enter lower price: ");
        double lowerPrice = ReadUtils.readPrice(scanner);
        if (lowerPrice == -1) {
            System.out.println("Invalid price");
            return;
        }

        System.out.print("Enter higher price (blank for no limit): ");
        double higherPrice;
        try {
            String higherPriceStr = scanner.nextLine();

            if (higherPriceStr.isEmpty()) {
                higherPrice = Integer.MAX_VALUE;
            }

            else {
                higherPrice = Double.parseDouble(higherPriceStr);
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return;
        }

        System.out.print("Sort in ascending (A) or descending (D) order: ");

        boolean isAscending;
        String orderStr = scanner.nextLine();

        if (orderStr.equals("A")) {
            isAscending = true;
        }

        else if (orderStr.equals("D")) {
            isAscending = false;
        }

        else {
            System.out.println("Invalid option");
            return;
        }

        List<MenuItem> result = menuManager.getItemsSortedByPrice(lowerPrice, higherPrice, isAscending);
        if (result.isEmpty()) {
            System.out.println("No items in this range.");
            return;
        }

        for(MenuItem menuItem : result) {
            System.out.println(menuItem.toStringWithReviews());
        }

    }
}
