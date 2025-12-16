package utils;

import domain.menu.MenuItem;
import domain.orders.Order;
import logic.MenuManager;
import logic.OrderManager;

import java.util.Scanner;

public class ReadUtils {
    public static double readPrice(Scanner scanner) {
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }

        return price;
    }

    public static MenuItem readMenuItem(Scanner scanner, MenuManager menuManager) {
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return null;
        }

        return menuManager.getItemByID(id);
    }

    public static Order readOrder(Scanner scanner, OrderManager orderManager) {
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return null;
        }

        return orderManager.getCurrentOrderByID(id);
    }


}
