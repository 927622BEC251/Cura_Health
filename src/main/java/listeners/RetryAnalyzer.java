package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import utilities.LoggerUtils;
import utilities.ScreenshotUtils;

public class RetryAnalyzer implements IRetryAnalyzer {
    private static final int MAX_RETRY = 1;
    private int attempts;

    @Override
    public boolean retry(ITestResult result) {
        if (attempts < MAX_RETRY) {
            attempts++;
            LoggerUtils.getLogger(RetryAnalyzer.class).info("Retrying test: {}", result.getName());
            try {
                ScreenshotUtils.capture(result.getName() + "_retry_" + attempts);
            } catch (RuntimeException ignored) {
                LoggerUtils.getLogger(RetryAnalyzer.class).warn("Retry screenshot was not captured.");
            }
            return true;
        }
        return false;
    }
}
