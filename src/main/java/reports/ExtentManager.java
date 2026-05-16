package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import utilities.ConfigReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ExtentManager {
    private static ExtentReports extentReports;
    private static Path latestReportPath;

    private ExtentManager() {
    }

    public static synchronized ExtentReports getExtentReports() {
        if (extentReports == null) {
            try {
                Files.createDirectories(Path.of("reports"));
            } catch (IOException exception) {
                throw new IllegalStateException("Unable to create reports directory", exception);
            }
            latestReportPath = Path.of("reports", "ExtentReport_"
                    + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".html");
            ExtentSparkReporter reporter = new ExtentSparkReporter(latestReportPath.toString());
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setDocumentTitle("CuraHealth Automation Report");
            reporter.config().setReportName("CuraHealth Regression Execution");

            extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
            extentReports.setSystemInfo("Application", "CuraHealth Demo Portal");
            extentReports.setSystemInfo("Browser", ConfigReader.getBrowser());
            extentReports.setSystemInfo("Base URL", ConfigReader.getBaseUrl());
            extentReports.setSystemInfo("Execution", "TestNG + Selenium Java");
        }
        return extentReports;
    }

    public static Path getLatestReportPath() {
        return latestReportPath;
    }
}
