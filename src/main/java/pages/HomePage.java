package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;

public class HomePage extends BasePage {
    private final By makeAppointmentButton = By.id("btn-make-appointment");
    private final By headline = By.cssSelector("h1");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goToLogin() {
        logger.info("Opening login page from home page");
        click(makeAppointmentButton);
        return new LoginPage(driver);
    }

    public AppointmentPage goToAppointment() {
        logger.info("Opening appointment page from home page");
        click(makeAppointmentButton);
        return new AppointmentPage(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(makeAppointmentButton) && textOf(headline).contains("CURA Healthcare Service");
    }

    public LoginPage openProtectedAppointmentWithoutSession() {
        openUrl(ConfigReader.getBaseUrl() + "/appointment.php#appointment");
        return new LoginPage(driver);
    }
}
