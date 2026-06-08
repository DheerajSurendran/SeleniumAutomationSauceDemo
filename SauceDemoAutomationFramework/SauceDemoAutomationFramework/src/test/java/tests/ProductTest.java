package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProducts() {

        LoginPage lp = new LoginPage(driver);

        lp.login("standard_user", "secret_sauce");

        InventoryPage ip = new InventoryPage(driver);

        System.out.println("Current URL : " + driver.getCurrentUrl());
        System.out.println("Browser Title : " + driver.getTitle());
        System.out.println("Page Heading : " + ip.getProductTitle());

        Assert.assertEquals(ip.getProductTitle(), "Products");

        System.out.println("Product Page Verified Successfully");
    }
}