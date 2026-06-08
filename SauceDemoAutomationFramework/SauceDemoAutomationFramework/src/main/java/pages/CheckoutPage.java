package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {


WebDriver driver;

By firstName = By.id("first-name");
By lastName = By.id("last-name");
By postalCode = By.id("postal-code");
By continueBtn = By.id("continue");

public CheckoutPage(WebDriver driver) {
    this.driver = driver;
}

public void enterCheckoutDetails(String fname, String lname, String zip) {

    try {

        System.out.println("====================================");
        System.out.println("CHECKOUT PAGE STARTED");
        System.out.println("Current URL : " + driver.getCurrentUrl());
        System.out.println("Current Title : " + driver.getTitle());
        System.out.println("====================================");

        Thread.sleep(5000);

        System.out.println("Typing First Name...");
        driver.findElement(firstName).sendKeys(fname);

        Thread.sleep(3000);

        System.out.println("Typing Last Name...");
        driver.findElement(lastName).sendKeys(lname);

        Thread.sleep(3000);

        System.out.println("Typing Postal Code...");
        driver.findElement(postalCode).sendKeys(zip);

        Thread.sleep(3000);

        System.out.println("Clicking Continue Button...");
        driver.findElement(continueBtn).click();

        Thread.sleep(5000);

        System.out.println("Continue clicked successfully");
        System.out.println("New URL : " + driver.getCurrentUrl());

    } catch (Exception e) {

        System.out.println("Checkout Exception Occurred");
        e.printStackTrace();

        System.out.println("Current URL : " + driver.getCurrentUrl());
        System.out.println("Current Title : " + driver.getTitle());
    }
}


}
