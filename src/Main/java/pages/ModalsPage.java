package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ModalsPage {
    private WebDriver driver;
    private By models = By.linkText("Entry ad");
    private By close = By.tagName("p");
    public ModalsPage(WebDriver driver){
        this.driver = driver;
    }
    public void clickModelsPage(){
        driver.findElement(models).click();

    }
    public void clickOnClose(){
        driver.findElement(close).click();

    }
}
