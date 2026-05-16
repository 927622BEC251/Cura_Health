package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;

public class ConfirmationPage extends BasePage {
    private final By heading = By.cssSelector("h2");
    private final By facility = By.id("facility");
    private final By admission = By.id("hospital_readmission");
    private final By program = By.id("program");
    private final By visitDate = By.id("visit_date");
    private final By comment = By.id("comment");
    private final By goHomeButton = By.cssSelector(".btn.btn-default");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return textOf(heading).contains("Appointment Confirmation");
    }

    public String getFacility() {
        return textOf(facility);
    }

    public String getAdmission() {
        return textOf(admission);
    }

    public String getProgram() {
        return textOf(program);
    }

    public String getVisitDate() {
        return textOf(visitDate);
    }

    public String getComment() {
        return textOf(comment);
    }

    public HomePage goToHomePage() {
        click(goHomeButton);
        return new HomePage(driver);
    }

    public AppointmentPage startAnotherAppointment() {
        openUrl(ConfigReader.getBaseUrl() + "/appointment.php#appointment");
        return new AppointmentPage(driver);
    }
}
