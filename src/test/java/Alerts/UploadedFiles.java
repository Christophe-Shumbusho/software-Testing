package Alerts;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UploadedFiles extends BaseTests {
    @Test
    public void testFileUpload(){
        var uploadPage = homePage.clickFileUpload();
        uploadPage.uploadFile("C:/Users/user/IdeaProjects/Testingautomation/resources/chromedriver.exe");
        Assert.assertEquals(uploadPage.getUploadedFiles(),"chromedriver.exe","Uploaded fails");
    }
}
