package tests;

import base.BaseTest;
import dataproviders.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AppointmentPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SidebarPage;

public class AuthTests extends BaseTest {
    @Test(dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class)
    public void validLoginOpensAppointmentPage(String username, String password) {
        AppointmentPage appointmentPage = openHomePage().goToLogin().loginAs(username, password);
        Assert.assertTrue(appointmentPage.isLoaded(), "Valid login should open appointment page.");
    }

    @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
    public void invalidLoginShowsErrorMessage(Object username, Object password, Object expectedMessage) {
        LoginPage loginPage = openHomePage().goToLogin()
                .submitInvalidLogin(username.toString(), password.toString());
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage.toString());
    }

    @Test
    public void emptyLoginShowsValidationError() {
        LoginPage loginPage = openHomePage().goToLogin().submitEmptyLogin();
        Assert.assertTrue(loginPage.getErrorMessage().contains("Login failed"));
    }

    @Test
    public void logoutReturnsUserToHomePage() {
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin());
        HomePage homePage = new SidebarPage(driver()).logout();
        Assert.assertTrue(homePage.isLoaded(), "Logout should navigate back to the public home page.");
        Assert.assertTrue(appointmentPage.currentUrl().contains("profile") || homePage.currentUrl().contains("katalon-demo-cura"));
    }

    @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
    public void intentionalFailureForScreenshotAndReportValidation(Object username, Object password, Object ignoredExpectedMessage) {
        LoginPage loginPage = openHomePage().goToLogin()
                .submitInvalidLogin(username.toString(), password.toString());
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Account locked after invalid login attempts.",
                "Intentional failure: the demo app does not lock accounts, so this validates failure screenshots and report evidence."
        );
    }
}
