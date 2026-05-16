package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;

public class SidebarPage extends BasePage {
    private final By menuToggle = By.id("menu-toggle");
    private final By homeLink = By.linkText("Home");
    private final By historyLink = By.linkText("History");
    private final By profileLink = By.linkText("Profile");
    private final By logoutLink = By.linkText("Logout");
    private final By loginLink = By.linkText("Login");

    public SidebarPage(WebDriver driver) {
        super(driver);
    }

    public SidebarPage open() {
        click(menuToggle);
        return this;
    }

    public HomePage goHome() {
        open();
        click(homeLink);
        return new HomePage(driver);
    }

    public HistoryPage goToHistory() {
        logger.info("Navigating to history page");
        openUrl(ConfigReader.getBaseUrl() + "/history.php#history");
        return new HistoryPage(driver);
    }

    public ProfilePage goToProfile() {
        logger.info("Navigating to profile page");
        openUrl(ConfigReader.getBaseUrl() + "/profile.php#profile");
        return new ProfilePage(driver);
    }

    public HomePage logout() {
        open();
        click(logoutLink);
        return new HomePage(driver);
    }

    public LoginPage goToLoginFromMenu() {
        open();
        click(loginLink);
        return new LoginPage(driver);
    }
}
