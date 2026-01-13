package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: View and Cart Brand Products
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Click on 'Products' page
 * 5. Verify 'BRANDS' section is visible
 * 6. Click on brand name 'Biba'
 * 7. Verify 'BIBA' header is visible
 * 8. Click on brand name 'Kookie Kids'
 * 9. Verify 'KOOKIE KIDS' header is visible
 */
@Test(groups = {"product", "cart"})
public class TC19_ViewAndCartBrandProducts{
    private utiles utils;
    private HomePage homePage;
    private ProductsPage productsPage;

    @Test
    public void testViewAndCartBrandProducts() {
        // Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Navigate to Products page
        homePage.clickProductsPage();
        assertTrue(productsPage.getBrandsHeader().contains("BRANDS"), "Brands section is invisible");
        System.out.println("Brands Header is visible: " + productsPage.getBrandsHeader());

        // Click on Biba brand
        homePage.clickBrandName("Biba");
        assertTrue(homePage.getBrandNameHeader().contains("BIBA"), "BIBA brand page is invisible");
        System.out.println("BIBA Header is visible: " + homePage.getBrandNameHeader());

        // Click on Kookie Kids brand
        homePage.clickBrandName("Kookie Kids");
        assertTrue(homePage.getBrandNameHeader().contains("KOOKIE KIDS"), "KOOKIE KIDS brand page is invisible");
        System.out.println("KOOKIE KIDS Header is visible: " + homePage.getBrandNameHeader());
    }

    @BeforeClass
    public void setUp(){
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC19");
    }

    @AfterClass
    public void tearDown() {
        utils.closeBrowser();
        System.out.println("Browser closed TC19");
    }

    @BeforeMethod
    public void setUpBeforeMethod() throws Exception {
        homePage = new HomePage(utils);
        productsPage = new ProductsPage(utils);
        System.out.println("Setup TC19");
    }

    @AfterMethod
    public void tearDownAfterMethod() throws Exception {
        System.out.println("Tear down TC19");
    }
}
