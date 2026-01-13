package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;


@Test(groups = {"checkout"})
public class TC24_DownloadInvoiceAfterPurchaseOrder {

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
    public void downloadInvoice(Payment users) {
        // Navigate to Home Page
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Add product to cart
        homePage.clickAddToCart("Men Tshirt");
        homePage.clickViewCartButton();
        assertTrue(cartPage.getCartHeader().contains("Shopping Cart"), "Cart page is invisible");
        System.out.println("CartPage Header is visible: " + cartPage.getCartHeader());

        // Proceed to Checkout
        cartPage.getProceedToCheckout();
        homePage.clickLogincart();

        // Signup new user
        assertTrue(loginPage.SignupHeader().contains("New User Signup!"), "Signup header is invisible");
        System.out.println("'New User Signup!' is visible");
        loginPage.signup(users.SignUpName, users.SignUpEmail);
        assertTrue(signupPage.getEnterInfoHeader().contains("ENTER ACCOUNT INFORMATION"), "Enter Account Information is invisible");
        System.out.println("'Enter Account Information' is visible");

        // Fill account info
        signupPage.fillSignupForm(users.gender, users.password, users.day,
                users.month, users.year, users.firstName, users.lastName, users.company,
                users.address1, users.address2, users.country, users.state,
                users.city, users.zipcode, users.mobileNumber);
        System.out.println("Account info filled");

        // Verify account creation
        assertTrue(signupPage.createdAccountHeader().contains("ACCOUNT CREATED!"), "ACCOUNT CREATED is invisible");
        System.out.println("'ACCOUNT CREATED' is visible");
        signupPage.clickContinueButton();
        assertTrue(homePage.getLogInText().contains(users.SignUpName));

        // Go to cart and checkout
        homePage.clickCart();
        cartPage.getProceedToCheckout();
        System.out.println("Checkout page is open");

        // Verify Address and Order
        assertTrue(cartPage.getAddressDetailsHeader().contains("Address Details"), "Address Details section is invisible");
        assertTrue(cartPage.getReviewYourOrderHeader().contains("Review Your Order"), "Review Your Order section is invisible");
        System.out.println("Order info verified");

        // Add comment
        cartPage.getAddComment(users.comment);
        System.out.println("Comment added successfully: " + users.comment);

        // Place order
        cartPage.clickPlaceOrderButton();
        placeOrderPage.EnterPaymentInfo(users.namePayment, users.cardNumber, users.cvc, users.ExpiryM, users.ExpiryY);
        System.out.println("Payment details added successfully");

        // Verify order success
        assertTrue(placeOrderPage.getSuccessMessage().contains("Congratulations! Your order has been confirmed!"), "Order not placed");
        System.out.println("Order placed successfully");

        // Download invoice
        placeOrderPage.clickDownloadInvoice();
        System.out.println("Invoice downloaded successfully");

        // Delete account after test
        homePage.DeleteAccount();
        homePage.clickDeleteAccount();
        System.out.println("Account Deleted Successfully");
        assertTrue(homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"), "Account deletion text invisible");
        System.out.println("'Account Deleted Successfully' is visible");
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
        System.out.println("Tear down Class");
        utils.closeBrowser();
    }

    @BeforeMethod
    public void setUp(){
        System.out.println("Start TC24_RegisterUser");
        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
        cartPage = new CartPage(utils);
        placeOrderPage = new PlaceOrderPage(utils);
    }

    @AfterMethod
    public void tearDown(){
        System.out.println("End TC24_RegisterUser");
    }
}
