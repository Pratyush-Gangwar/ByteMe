package ui.customer;

import com.iiitd.controllers.Controller;
import com.iiitd.controllers.ControllerManager;
import domain.users.Customer;
import javafx.application.Platform;
import javafx.stage.Stage;
import logic.MenuManager;
import logic.OrderManager;

import java.util.Scanner;

public class CustomerUI {
    private final BrowseMenuUI browseMenuUI;
    private final CartUI cartUI;
    private final OrderTrackingUI orderTrackingUI;
    private final Scanner scanner;
    private final Customer customer;

    public CustomerUI(Customer customer, MenuManager menuManager, OrderManager orderManager, Scanner scanner) {
        this.customer = customer;
        this.browseMenuUI = BrowseMenuUI.getInstance(menuManager, scanner);
        this.cartUI = new CartUI(customer, scanner);
        this.orderTrackingUI = new OrderTrackingUI(customer, orderManager, scanner);
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println();
            System.out.println("Customer UI");
            System.out.println("0. Exit");
            System.out.println("1. Browse Menu");
            System.out.println("2. Cart");
            System.out.println("3. Order Tracking");
            System.out.println("4. Become VIP");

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
                browseMenuUI.start();
            }

            else if (option == 2) {
                cartUI.start();
            }

            else if (option == 3) {
                orderTrackingUI.start();
            }

            else if (option == 4) {
                becomeVIP();
            }
        }
    }

    private void becomeVIP() {
        customer.setVIP(true);
        System.out.println("You're a VIP now.");
    }
}
