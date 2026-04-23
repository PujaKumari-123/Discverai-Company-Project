package OrangeHRM.utilities;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports getReporter() {

        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/report.html");
        reporter.config().setReportName("OrangeHRM Automation");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        return extent;
    }
}