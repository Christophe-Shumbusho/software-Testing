package waits;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class WaitsTests extends BaseTests {
    @Test
    public void testWaitsUntilHidden(){
        var loadingPage = homePage.clickDynamicLoadingPage().clickToExample1();
        loadingPage.clickStartButton();
        Assert.assertEquals(loadingPage.getLoadedText(),"Hello World!","Loaded text incorrect");

    }
}
