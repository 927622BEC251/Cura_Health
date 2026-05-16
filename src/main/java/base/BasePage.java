package base;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utilities.LoggerUtils;
import utilities.WaitUtils;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final Logger logger;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.logger = LoggerUtils.getLogger(getClass());
    }

    protected WebElement waitForElement(By locator) {
        return WaitUtils.visible(driver, locator);
    }

    protected void click(By locator) {
        WebElement element = WaitUtils.clickable(driver, locator);
        try {
            element.click();
        } catch (ElementClickInterceptedException exception) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String value) {
        WebElement element = waitForElement(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String textOf(By locator) {
        return waitForElement(locator).getText().trim();
    }

    protected String valueOf(By locator) {
        return waitForElement(locator).getAttribute("value");
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForElement(locator).isDisplayed();
        } catch (RuntimeException exception) {
            return false;
        }
    }

    protected void selectByVisibleText(By locator, String visibleText) {
        new Select(waitForElement(locator)).selectByVisibleText(visibleText);
    }

    protected String selectedText(By locator) {
        return new Select(waitForElement(locator)).getFirstSelectedOption().getText().trim();
    }

    protected void setCheckbox(By locator, boolean shouldBeChecked) {
        WebElement checkbox = waitForElement(locator);
        if (checkbox.isSelected() != shouldBeChecked) {
            checkbox.click();
        }
    }

    protected void scrollTo(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", waitForElement(locator));
    }

    protected void setDateWithJavaScript(By locator, String date) {
        WebElement element = waitForElement(locator);
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(date);
        ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", element);
    }

    protected void openUrl(String url) {
        driver.get(url);
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
