package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.utiles;

/**
 * ContactUsPage
 * --------------
 * This class handles all actions and validations related to:
 * - Contact Us page
 * - Filling and submitting contact form
 * - Handling alerts and success messages
 */
public class ContactUsPage {

    /* =========================
       Variables & Constructor
       ========================= */

    private WebDriver driver;
    private utiles utils;

    public ContactUsPage(utiles utils) {
        this.utils = utils;
    }

    /* =========================
       Contact Us Page Locators
       ========================= */

    private final By ContactusTitle =
            By.xpath("//h2[contains(text(),'Contact')]");

    private final By GetInTouchTitle =
            By.xpath("//h2[contains(text(),'Get')]");

    private final By Name =
            By.cssSelector("input[data-qa='name']");

    private final By Email =
            By.cssSelector("input[data-qa='email']");

    private final By Subject =
            By.cssSelector("input[data-qa='subject']");

    private final By YourMSG =
            By.id("message");

    private final By UploadFile =
            By.cssSelector("input[type='file']");

    private final By SubmitButton =
            By.cssSelector("input[type='submit']");

    private final By successMSG =
            By.cssSelector(".status.alert.alert-success");

    private final By homeBtn =
            By.cssSelector(".btn.btn-success");

    /* =========================
       Form Actions
       ========================= */

    // Enter user name
    public void EnterName(String name) {
        utils.sendKeys(Name, name);
    }

    // Enter user email
    public void EnterEmail(String email) {
        utils.sendKeys(Email, email);
    }

    // Enter subject
    public void EnterSubject(String subject) {
        utils.sendKeys(Subject, subject);
    }

    // Enter message
    public void EnterUrMSG(String message) {
        utils.sendKeys(YourMSG, message);
    }

    // Upload attachment file
    public void uploadFile(String path) {
        utils.sendKeys(UploadFile, path);
    }

    // Click submit button
    public void SubmitButton() {
        utils.click(SubmitButton);
    }

    // Accept confirmation alert
    public void AcceptAlert() {
        utils.acceptAlert();
    }

    // Click Home button after submission
    public void ClickOnHomeBtn() {
        utils.click(homeBtn);
    }

    /* =========================
       Validations & Getters
       ========================= */

    // Get "Get In Touch" title text
    public String getTitle() {
        return utils.getText(GetInTouchTitle);
    }

    // Get success message after form submission
    public String getSuccessMessage() {
        return utils.getText(successMSG);
    }

    /* =========================
       Business Flow
       ========================= */

    // Fill and submit Contact Us form
    public void fillContactUsForm(
            String name,
            String email,
            String subject,
            String message,
            String path) {

        EnterName(name);
        EnterEmail(email);
        EnterSubject(subject);
        EnterUrMSG(message);
        uploadFile(path);
        SubmitButton();
    }
}
