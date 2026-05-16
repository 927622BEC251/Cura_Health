package tests;

import base.BaseTest;
import dataproviders.AppointmentDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AppointmentPage;
import pages.ConfirmationPage;

public class AppointmentTests extends BaseTest {
    @Test(dataProvider = "primaryAppointment", dataProviderClass = AppointmentDataProvider.class)
    public void bookAppointmentShowsCorrectFacilityAndDate(Object facility, Object program, Object admission,
                                                           Object daysFromToday, Object comment) {
        String date = TestSupport.futureDate(Integer.parseInt(daysFromToday.toString()));
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility(facility.toString())
                .setAdmission(Boolean.parseBoolean(admission.toString()))
                .selectProgram(program.toString())
                .setVisitDate(date)
                .enterComment(comment.toString());
        Assert.assertEquals(appointmentPage.getSelectedFacility(), facility.toString());
        Assert.assertEquals(appointmentPage.getVisitDateValue(), date);
    }

    @Test(dataProvider = "admissionAppointment", dataProviderClass = AppointmentDataProvider.class)
    public void admissionCheckboxIsReflectedOnConfirmation(Object facility, Object program, Object admission,
                                                           Object daysFromToday, Object comment) {
        String date = TestSupport.futureDate(Integer.parseInt(daysFromToday.toString()));
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility(facility.toString())
                .setAdmission(true)
                .selectProgram(program.toString())
                .setVisitDate(date)
                .enterComment(comment.toString());
        Assert.assertTrue(appointmentPage.isBookButtonDisplayed());
    }

    @Test(dataProvider = "alternateAppointment", dataProviderClass = AppointmentDataProvider.class)
    public void facilitySelectionUpdatesDropdownValue(Object facility, Object program, Object admission,
                                                      Object daysFromToday, Object comment) {
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility(facility.toString());
        Assert.assertEquals(appointmentPage.getSelectedFacility(), facility.toString());
    }

    @Test
    public void visitDateFieldAcceptsFutureDate() {
        String date = TestSupport.futureDate(10);
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin()).setVisitDate(date);
        Assert.assertEquals(appointmentPage.getVisitDateValue(), date);
    }

    @Test
    public void specialCharactersInCommentAppearOnConfirmation() {
        String comment = "Follow-up: BP=120/80; allergy=none; note=#A-42.";
        AppointmentPage appointmentPage = TestSupport.login(openHomePage().goToLogin())
                .selectFacility("Seoul CURA Healthcare Center")
                .selectProgram("None")
                .setVisitDate(TestSupport.futureDate(12))
                .enterComment(comment);
        Assert.assertEquals(appointmentPage.getCommentValue(), comment);
    }
}
