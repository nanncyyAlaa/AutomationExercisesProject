package testPackage;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utiles.utiles;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Place Order after Logging in Before Adding Products
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Click 'Signup / Login' button
 * 5. Verify 'Login to your account' is visible
 * 6. Enter login credentials and click 'Login'
 * 7. Verify 'Logged in as username' is visible
 * 8. Add product 'Men Tshirt' to cart
 * 9. Click 'View Cart' button
 * 10. Verify 'Shopping Cart' page is visible
 * 11. Click 'Proceed To Checkout'
 * 12. Verify 'Address Details' and 'Review Your Order' sections are visible
 * 13. Add comment if any
 * 14. Click 'Place Order'
 * 15. Enter payment information (Name on Card, Card Number, CVC, Expiry Month/Year)
 * 16. Verify order success message
 */

@Test(groups = {"checkout", "smoke"})
public class TC16_PlaceorderLoginBeforeCheckout {

    private utiles utils;
    private HomePage homePage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private PlaceOrderPage placeOrderPage;

    static Payment[] users;

    @DataProvider(name = "usersData")
    public Payment[] data() {
        return users;
    }

    @Test(dataProvider = "usersData")
    public void testUsers(Payment users) {
        // Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"),"Home page header not found");
        System.out.println("Home page is visible: " + homePage.HomePageHeader());

        // Login Existing User
        homePage.clickSignupLogin();
        assertTrue(loginPage.LoginHeader().contains("Login to your account"),"Login header not found");
        System.out.println("Login page is visible: " + loginPage.LoginHeader());

        loginPage.login(users.LogInEmail, users.LogInPassword);
        System.out.println("Login done");

        assertTrue(homePage.getLogInText().contains("Logged in as"),"Logged in as is invisible");
        System.out.println("Logged in as visible: " + homePage.getLogInText());

        // Add product to Cart
        homePage.clickAddToCart("Men Tshirt");
        homePage.clickViewCartButton();
        assertTrue(cartPage.getCartHeader().contains("Shopping Cart"), "Cart page is invisible");
        System.out.println("CartPage Header is visible: " + cartPage.getCartHeader());

        // Proceed to Checkout
        cartPage.getProceedToCheckout();
        assertTrue(cartPage.getAddressDetailsHeader().contains("Address Details"), "Address details is invisible");
        assertTrue(cartPage.getReviewYourOrderHeader().contains("Review Your Order"), "Review Your Order is invisible");
        System.out.println("Order info verified");

        // Add comment and place order
        cartPage.getAddComment(users.comment);
        System.out.println("Comment added: " + users.comment);
        cartPage.clickPlaceOrderButton();

        // Enter payment info
        placeOrderPage.EnterPaymentInfo(users.namePayment, users.cardNumber, users.cvc, users.ExpiryM, users.ExpiryY);
        System.out.println("Payment details added successfully");

        // Verify order success
        assertTrue(placeOrderPage.getSuccessMessage().contains("Congratulations! Your order has been confirmed!"), "Order not placed");

        // Delete account (commented out in your version)
        // homePage.clickDeleteAccount();
        // assertTrue(homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"),"Account Deleted is invisible");
    }

    @BeforeClass
    public void setUpClass() throws FileNotFoundException {
        utils = new utiles();
        utils.initializeBrowser();
        users = HelperClass.ReadPaymentData("placeOrder.json");
        System.out.println("Users loaded: " + users.length);
    }

    @AfterClass
    public void tearDownClass()throws Exception {
        utils.closeBrowser();
        System.out.println("Browser closed TC16");
    }

    @BeforeMethod
    public void setUp() {
        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
        cartPage = new CartPage(utils);
        placeOrderPage = new PlaceOrderPage(utils);
        System.out.println("Setup done TC16");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Teardown done TC16");
    }
}






