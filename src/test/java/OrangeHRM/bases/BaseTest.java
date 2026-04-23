package OrangeHRM.bases;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.github.dockerjava.transport.DockerHttpClient.Request.Method;

import OrangeHRM.utilities.ConfigReader;
import OrangeHRM.utilities.DriverFactory;
import OrangeHRM.utilities.ExtentManager;
import OrangeHRM.utilities.ScreenshotUtil;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void startReport() {
        extent = ExtentManager.getReporter();
    }

    @BeforeMethod
    public void setup(Method method) {
        driver = DriverFactory.initDriver(ConfigReader.get("browser"));
        driver.get(ConfigReader.get("url"));

        test = extent.createTest(method.name());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, result.getThrowable());

            String path = ScreenshotUtil.capture(driver, result.getName());
            test.addScreenCaptureFromPath(path);

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else {
            test.log(Status.SKIP, "Test Skipped");
        }

        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void endReport() {
        extent.flush();
    }
}