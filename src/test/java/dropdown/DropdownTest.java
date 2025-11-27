package dropdown;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class DropdownTest extends BaseTests {
    @Test
    public void testSelectionOption(){
        var dropdown = homePage.clickDropdown();

        String option = "Option 1";
        dropdown.selectFromDropdown(option);
        var selectedOptions = dropdown.getSelectedOptions();
        assertEquals(selectedOptions.size(),1, "Incorrect number of selections");
        assertTrue(selectedOptions.contains(option),"Option is not selected");
    }

}
