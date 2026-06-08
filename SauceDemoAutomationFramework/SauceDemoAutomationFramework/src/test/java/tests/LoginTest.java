package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test

    public void loginTest() {

        LoginPage lp = new LoginPage(driver);

        lp.login("standard_user", "secret_sauce");

        System.out.println("Login Test Executed Successfully");

    }

}