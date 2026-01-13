package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;



@Test(groups = {"checkout"})
public class TC23_VerifyAddressDetailsInCheckout {

    private utiles utils;
    private HomePage homePage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private SignupPage signupPage;

    static Payment[] users;

    @DataProvider(name = "usersData")
    public Payment[] data() {
        return users;
    }

    @Test(dataProvider = "usersData")
    public void testVerifyAddressDetails(Payment users) {
        // Navigate to Home Page
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Signup/Login Page
        homePage.clickSignupLogin();
        assertTrue(loginPage.SignupHeader().contains("New User Signup!"), "Signup header is invisible");
        System.out.println("'New User Signup!' is visible");

        // Signup new user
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

        // Add product to cart
        homePage.clickAddToCart("Men Tshirt");
        homePage.clickViewCartButton();
        assertTrue(cartPage.getCartHeader().contains("Shopping Cart"), "Cart page is invisible");
        System.out.println("CartPage Header is visible: " + cartPage.getCartHeader());

        // Proceed to checkout
        cartPage.getProceedToCheckout();

        // Verify Address Details
        assertTrue(cartPage.getAddressDetailsHeader().contains("Address Details"), "Address Details section is invisible");

        assertTrue(cartPage.getAddress1().contains(users.address1), "Shipping Address 1 is incorrect");
        System.out.println("Shipping Address 1 verified: " + users.address1);

        assertTrue(cartPage.getAddress1Billing().contains(users.address1), "Billing Address 1 is incorrect");
        System.out.println("Billing Address 1 verified: " + users.address1);

        // Delete account after test
        homePage.DeleteAccount();
        homePage.clickDeleteAccount();
        System.out.println("Account Deleted Successfully");
        assertTrue(homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"), "Account Deleted is invisible");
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
        System.out.println("Start TC23_VerifyAddressDetailsInCheckout");
        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
        cartPage = new CartPage(utils);
    }

    @AfterMethod
    public void tearDown(){
        System.out.println("End TC23_VerifyAddressDetailsInCheckout");
    }
}
