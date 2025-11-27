package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.awt.*;

public class InfiniteScrollPage {
    private WebDriver driver;
    By textBlock = By.className("iscroll-added");
    public InfiniteScrollPage(WebDriver driver){
        this.driver = driver;
    }

    /**
     *Scroll until the paragraph with index specified in the view
     * @param index 1-based
     */
    public void scrollToParagraph(int index){
        String script = "window.scrollTo(0,document.body.scrollHeight)";
       var jsExecutor =  ((JavascriptExecutor)driver);
     while(getNumberOfParagraphPresent() < index){
         jsExecutor.executeScript(script);

     }
    }
    private int getNumberOfParagraphPresent(){
        return driver.findElements(textBlock).size();
    }

}
