package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {
    private final By heading = By.cssSelector("h2");
    private final By underConstructionMessage = By.cssSelector("#profile p");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return textOf(heading).contains("Profile");
    }

    public String getProfileMessage() {
        return textOf(underConstructionMessage);
    }
}
