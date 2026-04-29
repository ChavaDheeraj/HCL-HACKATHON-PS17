package com.srm.tests;

import com.srm.base.BaseTest;
import com.srm.pages.DynamicPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicTest extends BaseTest {

    @Test(priority=1)
    public void testDynamicElement() {

        DynamicPage page = new DynamicPage(driver);
        page.openDynamicPage();

        boolean before = page.isCheckboxPresent();
        
        page.clickRemove();

        boolean after = page.isCheckboxPresent();
        
        Assert.assertTrue(before && !after);

        
    }

    @Test(priority=2)
    public void testAddThenRemoveFlow() {

        DynamicPage page = new DynamicPage(driver);
        page.openDynamicPage();
        page.clickRemove();
        page.clickAdd();

        boolean isRemoveVisible = page.isRemoveButtonVisible();

        if (isRemoveVisible) {

           

            page.clickRemove();
            boolean removed = page.waitForGoneMessage();
            Assert.assertTrue(removed, "Checkbox was not removed again");


        } else {

            Assert.fail("Add operation failed → Remove button not visible");
        }
    }
}