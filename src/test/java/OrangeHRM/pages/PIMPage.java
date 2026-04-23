package OrangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import OrangeHRM.utilities.WaitUtils;

public class PIMPage {

    WebDriver driver;

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addEmployee = By.xpath("//button[normalize-space()='Add']");
    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By saveBtn = By.xpath("//button[@type='submit']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToPIM() {
        WaitUtils.waitForElement(driver, pimMenu).click();
    }

    public void addEmployee(String fName, String lName) {
        driver.findElement(addEmployee).click();
        WaitUtils.waitForElement(driver, firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(saveBtn).click();
    }

    public boolean isEmployeeCreated() {
        return driver.getCurrentUrl().contains("viewPersonalDetails");
    }
}