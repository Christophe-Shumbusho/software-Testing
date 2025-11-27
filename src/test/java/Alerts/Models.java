package Alerts;

import base.BaseTests;
import org.testng.annotations.Test;

public class Models extends BaseTests {
    @Test
    public void testModals(){
        var ModelPage = homePage.clickEntryAd();
        ModelPage.clickOnClose();
    }
}
