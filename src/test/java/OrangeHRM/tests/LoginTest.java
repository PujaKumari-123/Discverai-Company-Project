package OrangeHRM.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import OrangeHRM.bases.BaseTest;
import OrangeHRM.pages.DashboardPage;
import OrangeHRM.pages.LoginPage;
import OrangeHRM.utilities.DataProviders;
import OrangeHRM.*;
import OrangeHRM.utilities.*;

public class LoginTest extends BaseTest {

    Logger log = LogManager.getLogger(LoginTest.class);

    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class)
    public void verifyLogin(String username, String password) {

        log.info("Starting login test");

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button missing");

        loginPage.login(username, password);

        DashboardPage dashboard = new DashboardPage(driver);

        Assert.assertTrue(dashboard.isDashboardVisible(), "Dashboard not visible");
        log.info("Login successful");
    }
}