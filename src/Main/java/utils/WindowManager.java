package utils;

import org.openqa.selenium.WebDriver;

public class WindowManager {
    private WebDriver driver;
    private WebDriver.Navigation navigate;
    public WindowManager(WebDriver driver){
        this.driver = driver;
        navigate = driver.navigate();
    }
    public void goBack(){
        navigate.back();
    }
    public void goForward(){
        navigate.forward();
    }
    public void refreshPage(){
        navigate.refresh();
    }
    public void goTo(String url){
        navigate.to(url);
    }
    public void switchToText(String tabTitle){
        var window = driver.getWindowHandles();

        System.out.println("Number of tabs" + window);
        System.out.println("Window handels:");
        window.forEach(System.out::println);

        for(String windows: window){
            System.out.println("Switching to window:" + windows);
            driver.switchTo().window(windows);

            System.out.println("The current title of the window" + driver.getTitle());

            if(tabTitle.equals(driver.getTitle())){
                break;
            }
        }

    }


}
