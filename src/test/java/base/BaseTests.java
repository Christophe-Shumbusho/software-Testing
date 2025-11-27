package base;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import pages.HomePage;
import utils.WindowManager;
import utils.listener.EventReporter;

import java.io.File;
import java.io.IOException;
import java.util.*;
public class BaseTests {
    private WebDriver driver;
    protected HomePage homePage;
@BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");// So here we have set the property
        WebDriver baseDriver = new ChromeDriver(getChromeOptions());
        driver = new EventFiringDecorator(new EventReporter()).decorate(baseDriver);
        // Launch the browser
    driver.get("https://the-internet.herokuapp.com/");
    homePage = new HomePage(driver);//- Why constructor injection? It allows this page object to use the same browser session created in the test layer.
    setCookie();
    System.out.println(driver.getTitle());
        //driver.quit();// This method will close the page you have opened, and .close() close the window

    }


    @AfterMethod
    public void recordFailureTest(ITestResult result){
       if(ITestResult.FAILURE == result.getStatus()){
           var camera = (TakesScreenshot)driver;
           File screenshot = camera.getScreenshotAs(OutputType.FILE);
           //System.out.println("Screenshot taken:"  + screenshot.getAbsolutePath());
           try {
               Files.move(screenshot,new File("resources/screenshot" + result.getName()));
           }catch(IOException e){
               e.printStackTrace();


           }
       }

    }
//    @AfterMethod
//    public void takeScreenShot(){
//    var camera = (TakesScreenshot)driver;
//        File screenshot = camera.getScreenshotAs(OutputType.FILE);
//        //System.out.println("Screenshot taken:"  + screenshot.getAbsolutePath());
//        try {
//            Files.move(screenshot,new File("resources/screenshot/test.png"));
//        }catch(IOException e){
//            e.printStackTrace();
//
//
//        }
//    }
//    @AfterClass
//    public void tearDown(){
//        driver.quit();
//    }
    public WindowManager getWindowManager(){
    return new WindowManager(driver);
    }
    private ChromeOptions getChromeOptions(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-infobars");
        //options.addArguments("--headless=new");
        return options;

    }
    private void setCookie(){
    Cookie cookie = new Cookie.Builder("Chris","39").domain("the-internet.herokuapp.com")
            .build();
    driver.manage().addCookie(cookie);
    }

}

