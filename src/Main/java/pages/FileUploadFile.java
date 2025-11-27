package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadFile {
    private WebDriver driver;
    private By uploadFile = By.id("file-upload");
    private By uploadButton = By.id("file-submit");
    private By uploadedFiles = By.id("uploaded-files");

    public FileUploadFile(WebDriver driver){
        this.driver = driver;
    }
    public void clickUploadButton(){
        driver.findElement(uploadButton).click();
    }
    /**
     * Provide path of  file to the form then click upload button
     * @params absolutePathOfFile the complete path of file to upload.
     */
    public void uploadFile(String absolutePathOfFile){
        driver.findElement(uploadFile).sendKeys(absolutePathOfFile);
        clickUploadButton();
    }
    public String getUploadedFiles(){
        return driver.findElement(uploadedFiles).getText();
    }
}
