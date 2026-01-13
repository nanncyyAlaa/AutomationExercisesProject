package utiles;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
/**
 *
 * @author nancy
 */
public class utiles {
    private WebDriver driver;
    private static WebDriverWait explicitWait;

    //Initialize Chrome browser and maximize the window.
    public void initializeBrowser() {
        driver = new ChromeDriver() ;
        driver.manage().window().maximize();
        explicitWait = new WebDriverWait(driver , Duration.ofSeconds(10));
        System.out.println("Browser initialized");
    }

    //Set implicit wait timeout for the WebDriver.
    public void implicitWait(int seconds){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        System.out.println("set implicit wait to" + seconds);
    }

    //Explicitly wait for the presence of an element located by the given locator.
    public void explicitWait(By locator, int timeoutSeconds){
        new WebDriverWait(driver,Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
        System.out.println("explicit wait of an element"+ locator);
    }

    //Fluent wait with configurable timeout, polling interval, and custom timeout message.
    public void fluentWait(By locator, int timeoutSeconds, int pollingMillis, String timeoutMessage){
        new FluentWait<>(driver).withTimeout(Duration.ofSeconds(timeoutSeconds))
                .withMessage(timeoutMessage)
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .until(ExpectedConditions.presenceOfElementLocated(locator));
        System.out.println("fleunt wait of an element" + locator);
    }

    //Navigate to the specified URL in the browser.
    public void navigateToURL(String url){
        driver.get(url);
        System.out.println("navigated to url"+ url);
    }

    //Return the current page title.
    public String getPageTitle() {
        String Title =  driver.getTitle();
        System.out.println("current page Title : " + Title);
        return Title;
    }

    //Return the current page URL.
    public String getCurrentURL(){
        String CurrentURL = driver.getCurrentUrl();
        System.out.println("current URL is : " + CurrentURL);
        return CurrentURL ;
    }


    //Click on an element after waiting for it to be clickable.
    public void click(By locator) {
        WebElement element=  explicitWait.until(ExpectedConditions.elementToBeClickable(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);

        System.out.println("element clicked" + locator);
    }

    //hover over an element
    public void hover(By locator) {
        // Create Actions instance
        Actions actions = new Actions(driver);
        // Hover over the element
        actions.moveToElement(getElement(locator)).perform();
        System.out.println("element hovered" + locator);
    }

    //clear
    public void clear(By locator) {
        WebElement element=explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        System.out.println("element clear" + locator);
    }

    //get list of elements
    public static List<WebElement> findElements(By locator) {
        return explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public static WebElement getElement(By locator) {
        WebElement element=explicitWait.until(ExpectedConditions.presenceOfElementLocated(locator));
        return element.findElement(locator);
    }

    //Perform a right-click (context click) on an element.
    public void rightClick(By locator){
        WebElement element=explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Actions action = new Actions(driver);
        action.contextClick(element).perform();
        System.out.println("Right Clicked on element" + locator);
    }

    //Send keys (text) to an element.
    public void sendKeys(By locator, String text) {
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
        System.out.println("Send keys to element"+ locator);
    }

    //Get visible text from an element.
    public String getText(By locator) {
        String TextElement = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        System.out.println("the visible text from the element is :" + TextElement);
        return TextElement ;
    }

    //Select a dropdown option by visible text.
    public void selectDropdownByVisibleText(By locator, String visibleText){
        WebElement element = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select DropdownMenu = new Select(element);
        DropdownMenu.selectByVisibleText(visibleText);
        System.out.println("Selected dropdown value by visible text: " + visibleText);
    }

    //Select a dropdown option by value attribute.
    public void selectDropdownByValue(By locator, String value){
        WebElement element = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select select = new Select(element);
        select.selectByValue(value);
        System.out.println("visible value chosen :" + value);
    }

    //Select a dropdown option by index.
    public void selectDropdownByIndex(By locator, int index){
        WebElement element = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select select = new Select(element);
        select.selectByIndex(index);
        System.out.println("Selected dropdown by index is : "+ index);
    }

    //Drag source element and drop it on target element.
    public void dragAndDrop(By sourceLocator, By targetLocator) {
        WebElement source = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(sourceLocator));
        WebElement target = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(targetLocator));
        Actions action = new Actions(driver);
        action.dragAndDrop(source, target).perform();
        System.out.println("dragged element :" + source + "dropped item :" + target);
    }

    //Check a checkbox if not already checked.
    public void checkCheckbox(By locator){
        WebElement CheckBox = explicitWait.until(ExpectedConditions.elementToBeClickable(locator));
        if(!CheckBox.isSelected()){
           // CheckBox.click();
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", CheckBox);
            System.out.println("checked the checkbox" + locator);
        }
        else{
            System.out.println("checkbox already checked" + locator);
        }
    }

    //Uncheck a checkbox if currently checked.
    public void uncheckCheckbox(By locator){
        WebElement CheckBox = explicitWait.until(ExpectedConditions.elementToBeClickable(locator));
        if(CheckBox.isSelected()){
            CheckBox.click();
            System.out.println("Checkbox is unchecked :" + CheckBox);
        }
        else{
            System.out.println("checkbox already unchecked" + CheckBox);
        }
    }

    //Select a radio button if not already selected.
    public void selectRadioButton(By locator) {
        WebElement RadioButton = explicitWait.until(ExpectedConditions.elementToBeClickable(locator));
        if(!RadioButton.isSelected()){
            //RadioButton.click();
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", RadioButton);
            System.out.println("checked the Radio button" + locator);
        }
        else{
            System.out.println("radio button is already checked" + locator);
        }
    }
    //Switch browser window focus to window with given title.
    public void switchToWindowByTitle(String windowTitle) {
        String CurrentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window:allWindows){
            driver.switchTo().window(windowTitle);
            if(driver.getTitle().equals(windowTitle)){
                System.out.println("switched to window with title :" + windowTitle);
                return ;
            }
        }
        driver.switchTo().window(CurrentWindow);
        System.out.println("window with title :" + windowTitle + "not exist");
    }

    //Switch browser window focus to window with given handle if it exists.
    public void switchToWindowByHandle(String windowHandle){
        Set<String>allwindows = driver.getWindowHandles();
        if (allwindows.contains(windowHandle)){
            driver.switchTo().window(windowHandle);
            System.out.println("switched to window handle :"+ windowHandle);
        }
        else {
            System.out.println("window Handle" + windowHandle + "Doesn't exist");

        }

    }

    //Close the currently focused window.
    public void closeCurrentWindow(){
        driver.close();
        System.out.println("window closed");
    }

    //Navigate back in browser history.
    public void navigateBack(){
        driver.navigate().back();
        System.out.println("navigated Back ");
    }

    //Navigate forward in browser history.
    public  void navigateForward(){
        driver.navigate().forward();
        System.out.println("navigated forward");
    }

    //Refresh the current page.
    public void refreshPage() {
        driver.navigate().refresh();
        System.out.println("page refreshed");
    }

    //Scroll viewport to bring the element into view using Actions.scrollToElement().
    public void scrollToElement(By locator){
        WebElement element = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Actions action = new Actions(driver);
        action.scrollToElement(element).perform();
        System.out.println("Scrolled to element : " + element);
    }

    //Accept (click OK on) an active JavaScript alert.
    public void acceptAlert(){
        WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        System.out.println("Alert Accepted");
    }
    //Dismiss (click Cancel on) an active JavaScript alert.
    public void dismissAlert(){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        System.out.println("Alert Dismissed");
    }

    //Get the text content of an active JavaScript alert.
    public String getAlertText(){
        WebDriverWait wait = new WebDriverWait (driver , Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String AlertText = alert.getText();
        System.out.println("the displayed text of the alert is :" + AlertText);
        return AlertText;
    }

    //Send text input to a prompt alert and accept it.
    public void sendTextToAlert(String text){
        WebDriverWait wait = new WebDriverWait (driver , Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        System.out.println("Sent text to alert and accepted" + text);
    }

    //Close the browser and quit the WebDriver session.
    public void closeBrowser() {
        if(driver != null){
            driver.quit();
            System.out.println("browser closed");
        }
    }



}