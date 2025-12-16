import domain.users.Customer;
import domain.users.User;
import logic.UserManager;
import org.junit.jupiter.api.*;
import ui.LandingUI;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {
    private static User testUser;

    private final PrintStream originalSystemOut = System.out;
    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();

    private final InputStream originalSystemIn = System.in;

    @BeforeAll
    public static void setupClass() {
        UserManager userManager = UserManager.getInstance();
        testUser = new Customer("test@iiitd.ac.in", "pass");
        userManager.addUser(testUser);
    }

    @AfterAll
    public static void cleanup() {
        UserManager userManager = UserManager.getInstance();
        userManager.removeUser(testUser);
    }

    @BeforeEach
    public void setupTest() {
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    public void cleanUpTest() {
        System.setOut(originalSystemOut);
        System.setIn(originalSystemIn);
        LandingUI.deleteInstance();
    }

    @Test
    public void getUserByInvalidEmailIsNullTest() {
        UserManager userManager = UserManager.getInstance();
        User invalidEmailUser = userManager.getUserByEmail("invalidEmail");
        assertNull(invalidEmailUser);
    }

    @Test
    public void getUserByValidEmailIsNotNullTest() {
        UserManager userManager = UserManager.getInstance();
        User validUser = userManager.getUserByEmail(testUser.getEmail());
        assertEquals(testUser, validUser);
    }

    @Test
    public void attemptLoginWithIncorrectPasswordIsFalseTest() {
        boolean result = testUser.attemptLogin(testUser.getPassword() + "1");
        assertFalse(result);
    }

    @Test
    public void attemptLoginWithCorrectPasswordIsTrueTest() {
        boolean result = testUser.attemptLogin(testUser.getPassword());
        assertTrue(result);
    }

    @Test
    public void landingUIAttemptLoginByInvalidEmailPrintsMessage() {
        String input = "invalidEmail" + "\n" + testUser.getPassword() + "\n";
        String output = "Invalid credentials";

        landingUIAttemptLoginContainsOutputForInput(input, output, true);
    }

    @Test
    public void landingUIAttemptLoginByIncorrectPasswordPrintsMessage() {
        String input = testUser.getEmail() + "\n" + (testUser.getPassword() + "1") + "\n";
        String output = "Invalid credentials";

        landingUIAttemptLoginContainsOutputForInput(input, output, true);
    }

    @Test
    public void landingUIAttemptLoginWithCorrectPasswordPrintsNoMessage() {
        String input = testUser.getEmail() + "\n" + testUser.getPassword() + "\n";
        String output = "Invalid credentials";
        landingUIAttemptLoginContainsOutputForInput(input, output, false);
    }

    private void landingUIAttemptLoginContainsOutputForInput(String input, String expectedOutput, boolean contains) {
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        LandingUI landingUI = LandingUI.getInstance(new Scanner(System.in));
        landingUI.attemptLogin();

        assertEquals(contains, testOut.toString().contains(expectedOutput));
    }
}
