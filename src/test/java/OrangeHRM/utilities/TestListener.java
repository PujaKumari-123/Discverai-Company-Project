package OrangeHRM.utilities;

import org.testng.*;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.Status;

public class TestListener implements ITestListener {

    public void onTestStart(ITestResult result) {
        System.out.println("START: " + result.getName());
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("PASS: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        System.out.println("FAIL: " + result.getName());
    }

    public void onFinish(ITestContext context) {
        System.out.println("Execution Finished");
    }
}