package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.WaitUtils;

public class HistoryPage extends BasePage {
    private final By heading = By.cssSelector("h2");
    private final By historySection = By.id("history");
    private final By facilityValues = By.cssSelector("#history .panel-info #facility, #history .panel #facility");
    private final By dateValues = By.cssSelector("#history .panel-info #visit_date, #history .panel #visit_date");
    private final By noAppointmentText = By.cssSelector("#history .col-sm-12 p");

    public HistoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return textOf(heading).contains("History") && isDisplayed(historySection);
    }

    public boolean hasAppointments() {
        return !driver.findElements(facilityValues).isEmpty();
    }

    public boolean containsFacility(String expectedFacility) {
        WaitUtils.fluentWait(driver).until(webDriver -> isLoaded());
        return driver.findElements(facilityValues).stream().anyMatch(element -> element.getText().trim().equals(expectedFacility));
    }

    public boolean containsDate(String expectedDate) {
        WaitUtils.fluentWait(driver).until(webDriver -> isLoaded());
        return driver.findElements(dateValues).stream().anyMatch(element -> element.getText().trim().equals(expectedDate));
    }

    public String getEmptyMessage() {
        return textOf(noAppointmentText);
    }
}
