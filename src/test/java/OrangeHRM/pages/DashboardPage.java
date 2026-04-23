package OrangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import OrangeHRM.utilities.WaitUtils;

public class DashboardPage {

    WebDriver driver;

    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    By userDropdown = By.xpath("//p[@class='oxd-userdropdown-name']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardVisible() {
        return WaitUtils.waitForElement(driver, dashboardHeader).isDisplayed();
    }

    public boolean isUserLoggedIn() {
        return driver.findElement(userDropdown).isDisplayed();
    }
}