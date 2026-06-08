package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCart() {

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        InventoryPage ip = new InventoryPage(driver);
        ip.addBackpack();
        ip.openCart();

        CartPage cp = new CartPage(driver);
        cp.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterCheckoutDetails("Dheeraj", "Surendran", "682001");

        CheckoutCompletePage complete = new CheckoutCompletePage(driver);

        complete.finishOrder();

        complete.backToHome();

        System.out.println("Order completed successfully and returned to home page.");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}