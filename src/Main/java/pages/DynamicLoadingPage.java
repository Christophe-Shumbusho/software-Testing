package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage {
    private WebDriver driver;
    private String linkXPath_Format = ".//a[contains(text(),'%s')]";
    private By link_Example1 = By.xpath(String.format(linkXPath_Format,"Example 1"));
    public DynamicLoadingPage(WebDriver driver){
        this.driver = driver;
    }
    public DynamicLoadingExample1 clickToExample1(){
        driver.findElement(link_Example1).click();
        return new DynamicLoadingExample1(driver);
    }
}
