package frame;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FrameTest extends BaseTests {
    @Test
    public void testFrames(){
        var editorPage = homePage.clickToWysiwyg();
        editorPage.clearText();
        String text1 = "Christophe";
        String text2 = "Shumbusho";
        editorPage.setText(text1);
        editorPage.clickToDecreaseButton();
        editorPage.setText(text2);
        Assert.assertEquals(editorPage.getTextFromEditor(),text1+text2,"Text from editor is incorrect");
    }
}
