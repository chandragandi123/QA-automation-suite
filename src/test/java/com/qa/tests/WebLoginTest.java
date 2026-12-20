package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Cross-browser UI regression tests using Page Object Model and TestNG DataProvider.
 */
public class WebLoginTest extends BaseTest {
    private static final String LOGIN_URL = "https://the-internet.herokuapp.com/login";

    @DataProvider(name = "loginScenarios")
    public Object[][] loginScenarios() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!", "You logged into a secure area!"},
                {"tomsmith", "wrongpassword", "Your password is invalid!"},
                {"invaliduser", "SuperSecretPassword!", "Your username is invalid!"},
                {"", "", "Your username is invalid!"}
        };
    }

    @Test(dataProvider = "loginScenarios")
    public void verifyLoginScenarios(String username, String password, String expectedText) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(LOGIN_URL);
        loginPage.login(username, password);

        String message = loginPage.getFlashMessage();
        Assert.assertTrue(
                message.contains(expectedText),
                "Expected message containing [" + expectedText + "] but got [" + message + "]"
        );
    }
}
