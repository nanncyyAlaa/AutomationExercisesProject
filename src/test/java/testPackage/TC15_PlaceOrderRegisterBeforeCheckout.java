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
 * Test Case: Place Order after Registering Before Adding Products
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Click 'Signup / Login' button
 * 5. Verify 'New User Signup!' is visible
 * 6. Enter name and email, then click 'Signup'
 * 7. Fill all account information (Title, Name, Email, Password, DOB, Newsletter, Offers, Address, etc.)
 * 8. Click 'Create Account' button
 * 9. Verify 'ACCOUNT CREATED!' is visible and click 'Continue'
 * 10. Verify user is logged in
 * 11. Add product 'Men Tshirt' to cart
 * 12. Click 'View Cart' button
 * 13. Verify 'Shopping Cart' page is visible
 * 14. Click 'Proceed To Checkout'
 * 15. Verify 'Address Details' and 'Review Your Order' sections are visible
 * 16. Add comment if any
 * 17. Click 'Place Order'
 * 18. Enter payment information (Name on Card, Card Number, CVC, Expiry Month/Year)
 * 19. Verify order success message
 * 20. Delete account and verify 'ACCOUNT DELETED!'
 */

@Test(groups = {"checkout", "regression"})
public class TC15_PlaceOrderRegisterBeforeCheckout{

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
    public void testPayment(Payment users) {
        // Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Register New User
        homePage.clickSignupLogin();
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

        // Delete Account
        homePage.DeleteAccount();
        homePage.clickDeleteAccount();
        assertTrue(homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"), "Account Deleted is invisible");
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
        System.out.println("Browser closed TC15");
    }

    @BeforeMethod
    public void setUp() {
        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
        cartPage = new CartPage(utils);
        placeOrderPage = new PlaceOrderPage(utils);
        System.out.println("Setup done TC15");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Teardown done TC15");
    }
}
