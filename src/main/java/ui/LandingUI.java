package ui;

import com.iiitd.controllers.ControllerManager;
import domain.users.Administrator;
import domain.users.Customer;
import domain.users.User;
import javafx.application.Platform;
import logic.*;
import ui.admin.AdminUI;
import ui.customer.CustomerUI;

import java.util.Scanner;

public class LandingUI {
    private final Scanner scanner;
    private final UserManager userManager;
    private final MenuManager menuManager;
    private final OrderManager orderManager;

    private final AdminUI adminUI;
    private static LandingUI instance;

    public static LandingUI getInstance(Scanner scanner) {
        if (LandingUI.instance == null) {
            LandingUI.instance = new LandingUI(scanner);
        }

        return LandingUI.instance;
    }

    private LandingUI(Scanner scanner) {
        this.scanner = scanner;
        this.userManager = UserManager.getInstance();
        this.menuManager = MenuManager.getInstance();
        this.orderManager = OrderManager.getInstance();

        StatisticsManager statisticsManager = StatisticsManager.getInstance(orderManager);
        this.adminUI = AdminUI.getInstance(orderManager, menuManager, statisticsManager, scanner);
    }

    public void start() {

        while (true) {
                System.out.println();
                System.out.println("Home");
                System.out.println("0. Exit");
                System.out.println("1. Login as Admin");
                System.out.println("2. Login as Customer");
                System.out.println("3. Sign up as Customer");

                System.out.print("Enter option: ");
                int option;
                try {
                    option = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid option.");
                    continue;
                }

                // Commandline runs on a different thread from JavaFX application
                // but JavaFX methods such as stage.close() can only be called on the JavaFX thread
                // Platform.runLater() queues the specified command to run in JavaFX thread as soon as all other commands queued on the JavaFX thread finish
                if (option == 0) {
                    Platform.runLater(() -> {
                        ControllerManager controllerManager = ControllerManager.getInstance();
                        controllerManager.getStage().close();
                    });

                    Storage storage = Storage.getInstance();
                    storage.save();

                    return;
                }

                else if (option == 3) {
                    User user = register();
                    if (user == null) {
                        System.out.println("Email already exists");
                        return;
                    }

                    launchCustomerUI(user);
                    return;
                }

                User user = attemptLogin();
                if (user == null) {
                    continue;
                }

                if (option == 1) {
                    launchAdminUI(user);
                } else if (option == 2) {
                    launchCustomerUI(user);
                }
        }
    }

    private void launchAdminUI(User user) {
        if ( !(user instanceof Administrator) ) {
            System.out.println("Not an admin");
            return;
        }

        adminUI.start();
    }

    private void launchCustomerUI(User user) {
        if ( !(user instanceof Customer) ) {
            System.out.println("Not a customer");
            return;
        }

        Customer customer = (Customer) user;
        CustomerUI customerUI = new CustomerUI(customer, menuManager, orderManager, scanner);
        customerUI.start();
    }

    public User attemptLogin() {
        User user = getUserFromLoginCredentials();
        if (user == null) {
            System.out.println("Invalid credentials");
        }

        return user;
    }

    private User register() {
        System.out.println();
        System.out.println("Register");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userManager.getUserByEmail(email);
        if (user != null) {
            return null;
        }

        user = new Customer(email, password);
        userManager.addUser(user);

        return user;
    }

    private User getUserFromLoginCredentials() {
        System.out.println();
        System.out.println("Login");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userManager.getUserByEmail(email);
        if (user == null) {
            return null;
        }

        return ( user.attemptLogin(password) ? user : null );
    }

    public static void deleteInstance() {
        LandingUI.instance = null;
    }

}
