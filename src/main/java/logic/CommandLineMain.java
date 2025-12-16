package logic;

import com.iiitd.controllers.ControllerManager;
import domain.menu.Availablity;
import domain.users.Administrator;
import domain.users.Customer;
import domain.menu.MenuItem;
import ui.LandingUI;

import java.util.Scanner;

public class CommandLineMain {
    public static void startCommandLine(ControllerManager controllerManager) {
        Storage storage = Storage.getInstance();
        storage.load();

        Scanner scanner = new Scanner(System.in);
        OrderManager orderManager = OrderManager.getInstance();
        MenuManager menuManager = MenuManager.getInstance();
        UserManager userManager = UserManager.getInstance();
        StatisticsManager statisticsManager = StatisticsManager.getInstance(orderManager);

        if (storage.isFirstRun()) {
            MenuItem pizza = new MenuItem("Pizza", 10.99, "Main Dish", Availablity.AVAILABLE);
            MenuItem salad = new MenuItem("Salad", 8.50, "Salad", Availablity.AVAILABLE);
            MenuItem steak = new MenuItem("Steak", 18.50, "Main Dish", Availablity.AVAILABLE);
            MenuItem greenTea = new MenuItem("Green Tea", 4.75, "Drinks", Availablity.AVAILABLE);
            MenuItem lavaCake = new MenuItem("Lava Cake", 6.25, "Dessert", Availablity.AVAILABLE);
            MenuItem iceCream = new MenuItem("Ice Cream", 5.00, "Dessert", Availablity.AVAILABLE);

            MenuItem shrimp = new MenuItem("Shrimp", 15.99, "Main Dish", Availablity.UNAVAILABLE);
            MenuItem soup = new MenuItem("Soup", 12.50, "Soup", Availablity.UNAVAILABLE);

            menuManager.addMenuItem(pizza);
            menuManager.addMenuItem(shrimp);
            menuManager.addMenuItem(salad);
            menuManager.addMenuItem(steak);
            menuManager.addMenuItem(greenTea);
            menuManager.addMenuItem(lavaCake);
            menuManager.addMenuItem(iceCream);
            menuManager.addMenuItem(soup);

            Customer sayori = new Customer("sayori@iiitd.ac.in", "rainclouds");
            Customer monika = new Customer("monika@iiitd.ac.in", "our reality");
            Customer yuri = new Customer("yuri@iiitd.ac.in", "knives");
            Customer natsuki = new Customer("natsuki@iiitd.ac.in", "cupcakes");

            Administrator admin1 = new Administrator("admin@iiitd.ac.in", "admin");

            userManager.addUser(sayori);
            userManager.addUser(monika);
            userManager.addUser(yuri);
            userManager.addUser(natsuki);
            userManager.addUser(admin1);

            sayori.getCart().addItem(pizza, 2);
            sayori.getCart().addItem(iceCream, 1);
            orderManager.placeOrder(sayori.getCart());
            sayori.emptyCart();

            yuri.getCart().addItem(salad, 3);
            yuri.getCart().addItem(greenTea, 2);
            orderManager.placeOrder(yuri.getCart());
            yuri.emptyCart();
        }

        LandingUI landingUI = LandingUI.getInstance(scanner);
        landingUI.start();
    }
}