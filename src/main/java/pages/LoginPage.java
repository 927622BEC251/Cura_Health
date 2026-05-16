package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("txt-username");
    private final By passwordInput = By.id("txt-password");
    private final By loginButton = By.id("btn-login");
    private final By errorMessage = By.cssSelector(".text-danger");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public AppointmentPage loginAs(String username, String password) {
        logger.info("Logging in as {}", username);
        enterUsername(username);
        enterPassword(password);
        click(loginButton);
        return new AppointmentPage(driver);
    }

    public LoginPage submitInvalidLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        click(loginButton);
        return this;
    }

    public LoginPage submitEmptyLogin() {
        click(loginButton);
        return this;
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }

    public boolean isLoaded() {
        return isDisplayed(usernameInput) && isDisplayed(passwordInput);
    }
}
