package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }//- Why constructor injection? It allows this page object to use the same browser session created in the test layer.

    // A method for finding element passing in this file
    public LoginPage clickFormAuthentication(){
    // In order to find a element we need a webdriver
     clickLink("Form Authentication");// calling the generic method with a certain elements
        return new LoginPage(driver);
    }
    //Dropdown page method
    public DropdownPage clickDropdown(){
        clickLink("Dropdown");
        return new DropdownPage(driver);
    }
    //SendKeys method
    public KeyPressesPage clickKeyPresses(){
        clickLink("Key Presses");
        return new KeyPressesPage(driver);
    }
    public HoverPage clickHovers(){
        clickLink("Hovers");
        return new HoverPage(driver);
    }
    public AlertsPage clickJavaScriptAlerts(){
        clickLink("JavaScript Alerts");
        return new AlertsPage(driver);
    }
    public FileUploadFile clickFileUpload(){
        clickLink("File Upload");
        return new FileUploadFile(driver);
    }
    public ModalsPage clickEntryAd(){
        clickLink("Entry Ad");
        return new ModalsPage(driver);
    }
    public WaysiwygPage clickToWysiwyg(){
        clickLink("WYSIWYG Editor");
        return new WaysiwygPage(driver);
    }
    public DynamicLoadingPage clickDynamicLoadingPage(){
        clickLink("Dynamic Loading");
        return new DynamicLoadingPage(driver);
    }
    public LargeAndDeepPage clickInfiniteScroll(){
        clickLink("Large & Deep DOM");
        return new LargeAndDeepPage(driver);
    }
    public InfiniteScrollPage clickToInfiniteScrolls(){
        clickLink("Infinite Scroll");
        return new InfiniteScrollPage(driver);
    }
    public MultipleWindowsPage clickMultipleWindow(){
        clickLink("Multiple Windows");
        return new MultipleWindowsPage(driver);
    }
    public CountingPage clickOnCountingPage(){
        clickLink("Shifting Content");
        return new CountingPage(driver);
    }

    //Generic method
    public void clickLink(String linkText){
        driver.findElement(By.linkText(linkText)).click();



    }
}
