package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WaysiwygPage {
    private WebDriver driver;
    private String editorIframeId = "mce_0_ifr";
    private By decreaseIndentButton = By.cssSelector("#mceu_12 button");
    private By textArea = By.id("tinymce");
    public WaysiwygPage(WebDriver driver){
        this.driver = driver;
    }
    public void clearText(){
        switchToFrame();
        driver.findElement(textArea).clear();
        switchToMainArea();
    }
    public void setText(String text){
        switchToFrame();
        driver.findElement(textArea).sendKeys(text);
        switchToMainArea();
    }
    public void clickToDecreaseButton(){
        driver.findElement(decreaseIndentButton).click();
    }
    public String getTextFromEditor(){
        switchToFrame();
        String text = driver.findElement(textArea).getText();
        switchToMainArea();
        return text;
    }
    private void switchToFrame(){
        driver.switchTo().frame(editorIframeId);
    }
    private void switchToMainArea(){
        driver.switchTo().parentFrame();
    }

}
