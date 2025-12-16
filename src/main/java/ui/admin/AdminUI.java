package ui.admin;

import domain.menu.MenuItem;
import logic.MenuManager;
import logic.OrderManager;
import logic.StatisticsManager;

import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class AdminUI {
    private final MenuManagementUI menuManagementUI;
    private final OrderManagementUI orderManagementUI;
    private final Scanner scanner;
    private final StatisticsManager statisticsManager;
    private static AdminUI instance;

    public static AdminUI getInstance(OrderManager orderManager, MenuManager menuManager, StatisticsManager statisticsManager, Scanner scanner) {
        if (AdminUI.instance == null) {
            AdminUI.instance = new AdminUI(orderManager, menuManager, statisticsManager, scanner);
        }

        return AdminUI.instance;
    }

    private AdminUI(OrderManager orderManager, MenuManager menuManager, StatisticsManager statisticsManager, Scanner scanner) {
        this.scanner = scanner;
        this.menuManagementUI = MenuManagementUI.getInstance(menuManager, scanner);
        this.orderManagementUI = OrderManagementUI.getInstance(orderManager, scanner);
        this.statisticsManager = statisticsManager;
    }

    public void start() {

        while (true) {

            System.out.println();
            System.out.println("Admin UI");
            System.out.println("0. Exit");
            System.out.println("1. Menu Management");
            System.out.println("2. Order Management");
            System.out.println("3. Report Generation");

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
                menuManagementUI.start();
            }

            else if (option == 2) {
               orderManagementUI.start();
            }

            else if (option == 3) {
                reportGeneration();
            }
        }
    }

    private void reportGeneration() {
        System.out.println();
        System.out.println("Sales report");
        System.out.println("Total sales: " + statisticsManager.calculateTotalSales());
        System.out.println("Total orders: " + statisticsManager.countTotalOrders());
        System.out.println("Most popular items: ");

        Map<MenuItem, Integer> mostPopular = statisticsManager.findMostPopularItems();
        if (mostPopular.isEmpty()) {
            System.out.println("No items sold yet!");
            return;
        }

        for(MenuItem menuItem : mostPopular.keySet()) {
            System.out.println(menuItem + " Amount: " + mostPopular.get(menuItem));
        }

    }


}
