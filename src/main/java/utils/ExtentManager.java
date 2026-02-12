package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getExtent() {
        if (extent != null) return extent;

        String reportPath = ConfigReader.getOrDefault("reportPath", "test-output/ExtentReport.html");

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Project", "ParaBank Capstone");
        extent.setSystemInfo("Browser", ConfigReader.getOrDefault("browser", "chrome"));

        return extent;
    }
}