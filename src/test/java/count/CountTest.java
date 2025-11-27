package count;

import base.BaseTests;
import org.testng.annotations.Test;

public class CountTest extends BaseTests {
    @Test
    public void testCountLink(){
       var countPage =  homePage.clickOnCountingPage();
       countPage.shifting();
    }

}
