package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports createInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setReportName("Gin and Juice Automation Report");
            spark.config().setDocumentTitle("Automation Execution");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}
