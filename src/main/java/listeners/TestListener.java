package listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.IExecutionListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.DashboardManager;
import reports.ExtentManager;
import reports.ExtentTestManager;
import utilities.LoggerUtils;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener, IExecutionListener {
    private int passed;
    private int failed;
    private int skipped;

    @Override
    public void onExecutionStart() {
        ExtentManager.getExtentReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.setTest(ExtentManager.getExtentReports().createTest(result.getMethod().getMethodName()));
        LoggerUtils.getLogger(TestListener.class).info("START {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        passed++;
        ExtentTestManager.getTest().pass("Test passed");
        LoggerUtils.getLogger(TestListener.class).info("PASS {}", result.getMethod().getMethodName());
        ExtentTestManager.unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failed++;
        String screenshotPath = ScreenshotUtils.capture(result.getMethod().getMethodName());
        ExtentTestManager.getTest().fail(result.getThrowable(),
                MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        LoggerUtils.getLogger(TestListener.class).error("FAIL {}", result.getMethod().getMethodName(), result.getThrowable());
        ExtentTestManager.unload();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skipped++;
        ExtentTestManager.getTest().skip("Test skipped: " + result.getThrowable());
        ExtentTestManager.unload();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getExtentReports().flush();
    }

    @Override
    public void onExecutionFinish() {
        ExtentManager.getExtentReports().flush();
        String path = ExtentManager.getLatestReportPath() == null ? "Extent report unavailable" : ExtentManager.getLatestReportPath().toString();
        DashboardManager.writeDashboard(passed, failed, skipped, path);
    }
}
