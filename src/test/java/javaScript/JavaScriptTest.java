package javaScript;

import base.BaseTests;
import org.testng.annotations.Test;

public class JavaScriptTest extends BaseTests {
    @Test
    public void testToScrollTable(){
        homePage.clickInfiniteScroll().scrollToTable();
    }
    @Test
    public void testInfinitePageParagraph(){
        homePage.clickToInfiniteScrolls().scrollToParagraph(5);
    }

}
