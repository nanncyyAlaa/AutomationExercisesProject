package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Place Order while Registering during Checkout
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Add products to cart
 * 5. Click 'Cart' button
 * 6. Verify that cart page is displayed
 * 7. Click Proceed To Checkout
 * 8. Click 'Register / Login' button
 * 9. Fill all details in Signup and create account
 * 10. Verify 'ACCOUNT CREATED!' and click 'Continue' button
 * 11. Verify ' Logged in as username' at top
 * 12.Click 'Cart' button
 * 13. Click 'Proceed To Checkout' button
 * 14. Verify Address Details and Review Your Order
 * 15. Enter description in comment text area and click 'Place Order'
 * 16. Enter payment details: Name on Card, Card Number, CVC, Expiration date
 * 17. Click 'Pay and Confirm Order' button
 * 18. Verify success message 'Your order has been placed successfully!'
 * 19. Click 'Delete Account' button
 * 20. Verify 'ACCOUNT DELETED!' and click 'Continue' button
 */

@Test(groups = {"checkout", "regression"})
public class TC14_PlaceOrderRegisterWhileCheckout{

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
    public void placeOrder(Payment users) {
        // Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Add product to Cart
        homePage.clickAddToCart("Men Tshirt");
        homePage.clickViewCartButton();
        assertTrue(cartPage.getCartHeader().contains("Shopping Cart"), "Cart page is invisible");
        System.out.println("CartPage Header is visible: " + cartPage.getCartHeader());

        // Proceed to Checkout and Register
        cartPage.getProceedToCheckout();
        homePage.clickLogincart();
        assertTrue(loginPage.SignupHeader().contains("New User Signup!"), "Signup header is invisible");
        System.out.println("'New User Signup!' is visible");

        loginPage.signup(users.SignUpName, users.SignUpEmail);
        assertTrue(signupPage.getEnterInfoHeader().contains("ENTER ACCOUNT INFORMATION"), "Enter Account Information is invisible");
        System.out.println("'Enter Account Information' is visible");

        signupPage.fillSignupForm(users.gender, users.password, users.day,
                users.month, users.year, users.firstName, users.lastName, users.company, users.address1, users.address2,
                users.country, users.state, users.city, users.zipcode, users.mobileNumber);
        System.out.println("Account info filled");

        assertTrue(signupPage.createdAccountHeader().contains("ACCOUNT CREATED!"), "ACCOUNT CREATED is invisible");
        System.out.println("'ACCOUNT CREATED' is visible");
        signupPage.clickContinueButton();

        // Verify Logged In
        assertTrue(homePage.getLogInText().contains(users.SignUpName));
        homePage.clickCart();
        cartPage.getProceedToCheckout();
        System.out.println("Checkout page opened");

        // Verify Address and Review sections
        assertTrue(cartPage.getAddressDetailsHeader().contains("Address Details"), "Address details is invisible");
        assertTrue(cartPage.getReviewYourOrderHeader().contains("Review Your Order"), "Review Your Order is invisible");
        System.out.println("Order info sections are visible");

        // Add comment and place order
        cartPage.getAddComment(users.comment);
        System.out.println("Comment added: " + users.comment);
        cartPage.clickPlaceOrderButton();

        // Enter payment details
        placeOrderPage.EnterPaymentInfo(users.namePayment, users.cardNumber, users.cvc, users.ExpiryM, users.ExpiryY);
        System.out.println("Payment details entered");

        // Verify order confirmation
        assertTrue(placeOrderPage.getSuccessMessage().contains("Congratulations! Your order has been confirmed!"), "Order not placed");
        System.out.println("Order placed successfully");

        // Delete Account
        homePage.DeleteAccount();
        homePage.clickDeleteAccount();
        assertTrue(homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"), "Account deletion failed");
        System.out.println("Account Deleted Successfully");
        signupPage.clickContinueButton();
    }

    @BeforeClass
    public void setUpClass() throws FileNotFoundException {
        utils = new utiles();
        utils.initializeBrowser();
        users = HelperClass.ReadPaymentData("placeOrder.json");
        System.out.println("Users loaded: " + users.length);
    }

    @AfterClass
    public void tearDownClass() throws Exception {
        utils.closeBrowser();
        System.out.println("Browser closed TC14");
    }

    @BeforeMethod
    public void setUp() {

        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
        cartPage = new CartPage(utils);
        placeOrderPage = new PlaceOrderPage(utils);

        System.out.println("Setup done TC14");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Teardown done TC14");
    }
}
