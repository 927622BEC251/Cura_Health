package base;

import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.HomePage;
import utilities.ConfigReader;
import utilities.LoggerUtils;

public abstract class BaseTest {
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        LoggerUtils.getLogger(BaseTest.class).info("Starting CuraHealth test suite");
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        LoggerUtils.getLogger(getClass()).info("Starting class {}", getClass().getSimpleName());
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initializeDriver();
        DriverFactory.getDriver().get(ConfigReader.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        LoggerUtils.getLogger(getClass()).info("Finished class {}", getClass().getSimpleName());
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        LoggerUtils.getLogger(BaseTest.class).info("Finished CuraHealth test suite");
    }

    protected WebDriver driver() {
        return DriverFactory.getDriver();
    }

    protected HomePage openHomePage() {
        return new HomePage(driver());
    }
}
