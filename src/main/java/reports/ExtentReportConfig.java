package reports;

import com.aventstack.extentreports.ExtentReports;

public class ExtentReportConfig {

    private static ExtentReports extent = ExtentManager.createInstance();

    public static ExtentReports getReporter() {
        return extent;
    }
}
