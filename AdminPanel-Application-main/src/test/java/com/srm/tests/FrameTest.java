package com.srm.tests;

import com.srm.base.BaseTest;
import com.srm.pages.FramePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FrameTest extends BaseTest {

    @Test
    public void testIframeContent() {

        FramePage page = new FramePage(driver);
        page.openIframesPage();
        boolean result = page.canReadTextInsideIframe();
       
        Assert.assertTrue(result);

        
    }

    @Test
    public void testIframeInteraction() {

        FramePage page = new FramePage(driver);
        page.openIframesPage();
        boolean result = page.canInteractInsideIframe();
        
        Assert.assertTrue(result);

        
    }

    @Test
    public void testNestedFrame() {

        FramePage page = new FramePage(driver);
        page.openFramesPage();
        boolean result = page.canReadTextInsideNestedFrame();
        

        Assert.assertTrue(result);

    }

    @Test
    public void testSwitchBackToMainPage() {

        FramePage page = new FramePage(driver);
        page.openIframesPage();
        page.canReadTextInsideIframe(); 

        boolean result = page.mainPageIsAccessible();
        

        Assert.assertTrue(result);

    }
}