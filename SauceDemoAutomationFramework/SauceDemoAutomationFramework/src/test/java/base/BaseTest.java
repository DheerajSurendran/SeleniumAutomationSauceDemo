package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = DriverFactory.createDriver();

        driver.get("https://www.saucedemo.com");

    }

    @AfterMethod
public void tearDown() {

    try {
        Thread.sleep(10000);   // Keep browser open for 10 seconds
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    driver.quit();
}

}