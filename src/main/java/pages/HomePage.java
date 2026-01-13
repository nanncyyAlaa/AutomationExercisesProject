package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.utiles;

/**
 * HomePage
 * ---------
 * This class represents all interactions with:
 * - Home page navigation bar
 * - Products & Cart actions
 * - Categories & Brands
 * - Subscription section
 * - General homepage validations
 */
public class HomePage {

    /* =========================
       Variables & Constructor
       ========================= */

    WebDriver driver;
    utiles utiles = new utiles();

    public HomePage(utiles utiles) {
        this.utiles = utiles;
    }

    /* =========================
       Navigation Bar Locators
       ========================= */

    private final By SignupLoginNav = By.cssSelector("a[href='/login']");
    private final By ProductsNav = By.cssSelector("a[href='/products']");
    private final By cartNav = By.cssSelector("a[href='/view_cart']");
    private final By ContactsNav = By.cssSelector("a[href='/contact_us']");
    private final By HomeNav = By.xpath("//*[@id='header']/div/div/div/div[2]/div/ul/li[1]/a");
    private final By TestcasesNav = By.cssSelector("a[href='/test_cases']");
    private final By DeleteAccountBtn = By.cssSelector("a[href='/delete_account']");
    private final By Logout = By.cssSelector("a[href='/logout']");

    /* =========================
       Home Page Main Locators
       ========================= */

    private final By HomePageHeaderLocator = By.cssSelector("#slider-carousel h1");
    private final By LoggedInAs = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By AccountDeleted = By.cssSelector("#form [data-qa = 'account-deleted']");
    private final By TestcasesPage = By.xpath("//b[contains(text(),'Test Cases')]");

    /* =========================
       Subscription Section Locators
       ========================= */

    private final By SubscriptionHeader = By.xpath("//h2[contains(text(),'Subscription')]");
    private final By SubscriptionEmail = By.id("susbscribe_email");
    private final By SubscriptionBtn = By.id("subscribe");
    private final By SubscriptionConfirmation = By.cssSelector("div.alert-success");

    /* =========================
       Products & Cart Locators
       ========================= */

    private final By ProductName = By.cssSelector(".productinfo p");
    private final By LoginSignUpCart = By.cssSelector("a[href='/login'] u");
    private final By ViewCartButton = By.cssSelector("a[href='/view_cart'] u");

    private By ViewProductLink(String productName) {
        return By.xpath("//p[contains(text(),'" + productName + "')]/following::a[contains(text(),'View Product')][1]");
    }

    private By AddToCart(String productName) {
        return By.xpath("//div[contains(@class,'productinfo')]/p[text()='" + productName + "']/following-sibling::a");
    }

    /* =========================
       Category Locators
       ========================= */

    private final By CategoryHeader = By.xpath("//h2[text()='Category']");
    private final By WomenCategory = By.cssSelector("a[href='#Women']");
    private final By MenCategory = By.cssSelector("a[href ='#Men']");
    private final By KidsCategory = By.cssSelector("a[href ='#Kids']");
    private final By DressCategory = By.cssSelector("#Women a[href ='/category_products/1']");
    private final By TshirtsCategory = By.cssSelector("a[href ='/category_products/3']");
    private final By TshirtsHeader = By.xpath("//h2 [contains(text(),'Men')]");
    private final By DressCategoryHeader = By.xpath("//h2[contains(text(),'Dress')]");

    /* =========================
       Brand & Recommendation Locators
       ========================= */

    private By BrandName(String brandName) {
        return By.cssSelector("a[href='/brand_products/" + brandName + "']");
    }

    public final By BrandHeader = By.cssSelector("h2.title");
    public final By RecommendedHeader = By.cssSelector(".recommended_items h2");
    public final By scrollUpArrow = By.id("scrollUp");

    /* =========================
       Navigation Actions
       ========================= */

    public void clickSignupLogin() {
        utiles.click(SignupLoginNav);
    }

    public void clickLogout() {
        utiles.click(Logout);
    }

    public void clickDeleteAccount() {
        utiles.click(DeleteAccountBtn);
    }

    public void clickTestcases() {
        utiles.click(TestcasesNav);
    }

    public void clickContactUs() {
        utiles.click(ContactsNav);
    }

    public void clickCart() {
        utiles.click(cartNav);
    }

    public void clickProductsPage() {
        utiles.click(ProductsNav);
    }

    /* =========================
       Getters & Validations
       ========================= */

    public String DeleteAccount() {
        return utiles.getText(DeleteAccountBtn);
    }

    public String HomePageHeader() {
        return utiles.getText(HomePageHeaderLocator);
    }

    public String getAccountDeletedText() {
        return utiles.getText(AccountDeleted);
    }

    public String getLogInText() {
        return utiles.getText(LoggedInAs);
    }

    public String getTestcasesPage() {
        return utiles.getText(TestcasesPage);
    }

    /* =========================
       Subscription Actions
       ========================= */

    public String getSubscriptionHeader() {
        return utiles.getText(SubscriptionHeader);
    }

    public void EnterSubscriptionEmail(String email) {
        utiles.sendKeys(SubscriptionEmail, email);
    }

    public void clickSubscriptionBtn() {
        utiles.click(SubscriptionBtn);
    }

    public String getSubscriptionConfirmation() {
        return utiles.getText(SubscriptionConfirmation);
    }

    public void scrollToSubscription() {
        utiles.scrollToElement(SubscriptionHeader);
    }

    /* =========================
       Scrolling Actions
       ========================= */

    public void scrollToAutomationHeader() {
        utiles.scrollToElement(HomePageHeaderLocator);
    }

    public void clickscrollUp() {
        utiles.click(scrollUpArrow);
    }

    /* =========================
       Product & Cart Actions
       ========================= */

    public String getProductName(int index) {
        return utiles.findElements(ProductName).get(index).getText();
    }

    public void clickAddToCart(String productName) {
        utiles.scrollToElement(ViewProductLink(productName));
        utiles.hover(AddToCart(productName));
        utiles.click(AddToCart(productName));
    }

    public void clickLogincart() {
        utiles.click(LoginSignUpCart);
    }

    public void clickViewCartButton() {
        utiles.click(ViewCartButton);
    }

    /* =========================
       Category Actions
       ========================= */

    public String getCategoryHeader() {
        return utiles.getText(CategoryHeader);
    }

    public void clickWomenCategory() {
        utiles.click(WomenCategory);
    }

    public void clickMenCategory() {
        utiles.click(MenCategory);
    }

    public void clickKidsCategory() {
        utiles.click(KidsCategory);
    }

    public void clickDressCategory() {
        utiles.click(DressCategory);
    }

    public String getDressCategoryHeader() {
        return utiles.getText(DressCategoryHeader);
    }

    public void clickTshirtsCategory() {
        utiles.click(TshirtsCategory);
    }

    public String getTshirtsHeader() {
        return utiles.getText(TshirtsHeader);
    }

    /* =========================
       Brand & Recommendation Actions
       ========================= */

    public void clickBrandName(String brandName) {
        utiles.scrollToElement(BrandName(brandName));
        utiles.click(BrandName(brandName));
    }

    public String getBrandNameHeader() {
        return utiles.getText(BrandHeader);
    }

    public String getRecommendedHeader() {
        utiles.scrollToElement(RecommendedHeader);
        return utiles.getText(RecommendedHeader);
    }

    /* =========================
       Utils Setter
       ========================= */

    public void setUtiles(utiles utiles) {
        this.utiles = utiles;
    }
}

