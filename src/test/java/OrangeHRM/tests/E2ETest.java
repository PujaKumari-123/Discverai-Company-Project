package OrangeHRM.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import OrangeHRM.bases.BaseTest;
import OrangeHRM.pages.DashboardPage;
import OrangeHRM.pages.LoginPage;
import OrangeHRM.pages.PIMPage;
import OrangeHRM.utilities.ConfigReader;

public class E2ETest extends BaseTest {

    @Test
    public void fullE2EFlow() {

        LoginPage login = new LoginPage(driver);
        login.login(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );

        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isDashboardVisible(), "Login failed");

        PIMPage pim = new PIMPage(driver);
        pim.goToPIM();

        pim.addEmployee("Prince", "Raj");

        Assert.assertTrue(pim.isEmployeeCreated(), "Employee creation failed");
    }
}