package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CartPage extends BasePage {

    By checkout = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void clickCheckout() {

        try {

            // Stay on Cart page for 5 seconds
            Thread.sleep(5000);

            driver.findElement(checkout).click();

            // Stay on Checkout page for 5 seconds
            Thread.sleep(5000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

}