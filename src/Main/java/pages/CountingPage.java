package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CountingPage {
    private WebDriver driver;
    private By shifting = By.linkText("Shifting Content");
    private By menu = By.linkText("Example 1: Menu Element");
    public CountingPage(WebDriver driver){
        this.driver = driver;
    }
    public void shifting(){
        driver.findElement(shifting).click();
        driver.findElement(menu).click();

    }
}
