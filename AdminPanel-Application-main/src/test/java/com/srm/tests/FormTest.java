package com.srm.tests;

import com.srm.base.BaseTest;
import com.srm.pages.FormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTest extends BaseTest {

    @Test
    public void testValidForm() {

        FormPage page = new FormPage(driver);
        page.open();
        page.fillForm("Dheeraj", "Dheeraj@221665", "Hello");

        page.selectCheckbox("cb1");     
        page.selectRadio("rd2");      
        page.selectMultiple("Selection Item 1", "Selection Item 3");

        page.selectDropdown("Drop Down Item 3"); 
        page.submit();

        String result = page.getResult();
       
        Assert.assertTrue(result.contains("Dheeraj"));
        Assert.assertTrue(result.contains("Drop Down Item 3"));
        Assert.assertTrue(result.contains("rd2"));

       
    }

    @Test
    public void testEmptyForm() {

        FormPage page = new FormPage(driver);
        page.open();
        page.submit();

        String result = page.getResult();

        Assert.assertFalse(result.isEmpty());
        
    }
}