package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Contact Us Form Submission
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Contact Us' button
 * 5. Verify 'GET IN TOUCH' is visible
 * 6. Enter name, email, subject and message
 * 7. Upload file
 * 8. Click 'Submit' button
 * 9. Click OK button
 * 10. Verify success message 'Success! Your details have been submitted successfully.' is visible
 * 11. Click 'Home' button and verify that landed to home page successfully
 */
@Test(groups = {"regression"})
public class TC06_ContactUsForm {

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private ContactUsPage contactUsPage;
    private utiles utils;

    static ContactUs[] contactUs;

    /* =========================
       Data Provider
       ========================= */
    @DataProvider(name = "Data")
    public ContactUs[] getData() {
        return contactUs;
    }

    /* =========================
       Test Case
       ========================= */
    @Test(dataProvider = "Data")
    public void contactUsForm(ContactUs contactUs) {

        // Navigate to application
        utils.navigateToURL("https://automationexercise.com/");


        // Verify home page header
        assertTrue(homePage.HomePageHeader().contains("Automation"), "the home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Click Contact Us
        homePage.clickContactUs();

        // Verify Contact Us title
        assertTrue(contactUsPage.getTitle().contains("GET IN TOUCH"), "the title is invisible");
        System.out.println("Title is visible: " + contactUsPage.getTitle());

        // Fill the form
        contactUsPage.fillContactUsForm(contactUs.name, contactUs.email, contactUs.subject, contactUs.message, contactUs.filePath);
        System.out.println("Form filled");

        // Accept alert
        contactUsPage.AcceptAlert();

        // Verify success message
        assertTrue(contactUsPage.getSuccessMessage().contains("Success! Your details have been submitted successfully."),
                "Message not visible");
        System.out.println("Successfully validated contact");

        // Click Home button
        contactUsPage.ClickOnHomeBtn();

        // Verify home page again
        assertTrue(homePage.HomePageHeader().contains("Automation"), "the home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void setupClass() throws IOException {
        utils = new utiles();
        utils.initializeBrowser();

        // Load test data
        contactUs = HelperClass.ReadContactUs("ContactUsData.json");
        System.out.println("ContactUs info loaded: " + contactUs.length);
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void tearDownClass() throws IOException {
        utils.closeBrowser();
        System.out.println("Successfully Closed Browser");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void beforeMethod() {
        homePage = new HomePage(utils);
        contactUsPage = new ContactUsPage(utils);
        System.out.println("Before method TC06");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void afterMethod() {
        System.out.println("After method TC06");
    }
}
