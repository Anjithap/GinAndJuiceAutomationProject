package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;
import utils.TestDataUtil;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin() {
        LoginPage login = new LoginPage(getDriver());
        login.openLoginPage(ConfigReader.getProperty("baseUrl"));
        login.login(TestDataUtil.getValidUsername(), TestDataUtil.getValidPassword());
        Assert.assertTrue(login.isMyAccountVisible(), "My Account not visible after valid login");
    }

    @Test
    public void invalidLogin() {
        LoginPage login = new LoginPage(getDriver());
        login.openLoginPage(ConfigReader.getProperty("baseUrl"));
        login.login(TestDataUtil.getInvalidUsername(), "WrongPass");
        Assert.assertTrue(login.isLoginErrorDisplayed(), "Error not shown for invalid login");
    }

    @Test
    public void emptyUsernameLogin() {
        LoginPage login = new LoginPage(getDriver());
        login.openLoginPage(ConfigReader.getProperty("baseUrl"));
        login.login("", "SomePass");
        Assert.assertTrue(login.isLoginErrorDisplayed(), "Error not shown for empty username");
    }

    @Test
    public void specialCharactersUsernameLogin() {
        LoginPage login = new LoginPage(getDriver());
        login.openLoginPage(ConfigReader.getProperty("baseUrl"));
        login.login("!@#$%^", "Pass123");
        Assert.assertTrue(login.isLoginErrorDisplayed(), "Error not shown for special char username");
    }

    @Test
    public void logoutFeature() {
        LoginPage login = new LoginPage(getDriver());
        login.openLoginPage(ConfigReader.getProperty("baseUrl"));
        login.login(TestDataUtil.getValidUsername(), TestDataUtil.getValidPassword());
        Assert.assertTrue(login.isMyAccountVisible(), "My Account not visible before logout");
        login.logout();
        Assert.assertTrue(login.isLoginButtonVisible(), "Login button not visible after logout");
    }
}
