package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AppointmentPage;
import pages.ConfirmationPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class FormValidationTests extends BaseTest {
    @Test
    public void bookingWithoutDateKeepsUserOnAppointmentPage() {
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility("Hongkong CURA Healthcare Center")
                .enterComment("Missing date validation.");
        appointmentPage.book();
        Assert.assertTrue(appointmentPage.isBookButtonDisplayed());
    }

    @Test
    public void loginWithBlankPasswordShowsErrorMessage() {
        LoginPage loginPage = openHomePage().goToLogin()
                .submitInvalidLogin(ConfigReader.getUsername(), "");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Login failed"));
    }

    @Test
    public void longCommentIsNotTruncatedOnConfirmation() {
        String comment = "Automation long comment validation ".repeat(8).trim();
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility("Hongkong CURA Healthcare Center")
                .selectProgram("Medicare")
                .setVisitDate(TestSupport.futureDate(15))
                .enterComment(comment);
        Assert.assertEquals(appointmentPage.getCommentValue(), comment);
    }

    @Test
    public void boundaryOneCharacterCommentIsAccepted() {
        String comment = "A";
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility("Tokyo CURA Healthcare Center")
                .selectProgram("Medicaid")
                .setVisitDate(TestSupport.futureDate(16))
                .enterComment(comment);
        Assert.assertEquals(appointmentPage.getCommentValue(), comment);
    }

}
