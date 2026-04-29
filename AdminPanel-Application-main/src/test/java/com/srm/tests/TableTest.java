package com.srm.tests;

import com.srm.base.BaseTest;
import com.srm.pages.TablePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TableTest extends BaseTest {

    @Test
    public void testStaticTableHeaders() {

        TablePage page = new TablePage(driver);
        page.openStaticTable();
        Assert.assertTrue(page.isTableDisplayed(), "Table not displayed");
        List<String> headers = page.getHeaders();

       

        Assert.assertTrue(headers.contains("Name"));
        Assert.assertTrue(headers.contains("Amount"));

        
    }

    @Test
    public void testDynamicTableRefresh() {

        TablePage page = new TablePage(driver);

        page.openDynamicTable();

        String before = page.getFirstRowText();
        

        page.refreshDynamicTable();

        String after = page.getFirstRowText();
        
        Assert.assertNotEquals(before, after);
        Assert.assertTrue(page.pageContainsText("Selenium"));

      
    }
}