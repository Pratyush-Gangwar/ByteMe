import domain.menu.Availablity;
import domain.menu.MenuItem;
import domain.orders.Cart;
import domain.users.Customer;
import logic.MenuManager;
import logic.UserManager;
import org.junit.jupiter.api.*;
import ui.LandingUI;
import ui.customer.CartUI;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {
    private static Customer testCustomer;
    private static MenuItem testItem;

    private final PrintStream originalSystemOut = System.out;
    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream originalSystemIn = System.in;

    @BeforeAll
    public static void setupClass() {
        UserManager userManager = UserManager.getInstance();
        MenuManager menuManager = MenuManager.getInstance();

        testCustomer = new Customer("test@iiitd.ac.in", "pass");
        testItem = new MenuItem("test", 10, "testCategory", Availablity.UNAVAILABLE);

        menuManager.addMenuItem(testItem);
        userManager.addUser(testCustomer);
    }

    @AfterAll
    public static void cleanupClass() {
        MenuManager menuManager = MenuManager.getInstance();
        UserManager userManager = UserManager.getInstance();

        menuManager.removeMenuItem(testItem);
        userManager.removeUser(testCustomer);

    }

    @BeforeEach
    public void setupTest() {
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    public void cleanupTest() {
        System.setOut(originalSystemOut);
        System.setIn(originalSystemIn);

        testCustomer.emptyCart();
        testItem.setAvailability(Availablity.UNAVAILABLE);
    }

    @Test
    public void addingUnavailableOrderToCartDoesntInsertItemTest() {
        Cart cart = testCustomer.getCart();
        cart.addItem(testItem, 1);
        assertFalse(cart.containsItem(testItem));
    }

    @Test
    public void addingAvailableOrderToCartInsertsItemTest() {
        testItem.setAvailability(Availablity.AVAILABLE);

        Cart cart = testCustomer.getCart();
        cart.addItem(testItem, 1);
        assertTrue(cart.containsItem(testItem));
    }

    @Test
    public void cartUIAddingUnavailableOrderPrintsMessageTest() {
        String input = testItem.getItemID() + "\n";
        String output = "Item unavailable";

        cartUIAddItemContainsOutputForInput(input, output, true);
    }

    @Test
    public void cartUIAddingAvailableOrderPrintsNoMessageTest() {
        testItem.setAvailability(Availablity.AVAILABLE);

        String input = testItem.getItemID() + "\n" + 1 + "\n";
        String output = "Item unavailable";

        cartUIAddItemContainsOutputForInput(input, output, false);
    }

    private void cartUIAddItemContainsOutputForInput(String input, String expectedOutput, boolean contains) {
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        CartUI cartUI = new CartUI(testCustomer, new Scanner(System.in));
        cartUI.addItem();

        assertEquals(contains, testOut.toString().contains(expectedOutput));
    }


}
