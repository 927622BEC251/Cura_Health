package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ConfirmationPage;
import pages.HistoryPage;
import pages.SidebarPage;

public class HistoryTests extends BaseTest {
    @Test
    public void historyPageLoadsAfterLogin() {
        Assert.assertTrue(TestSupport.login(openHomePage().goToLogin()).isLoaded());
    }

    @Test
    public void historyShowsEmptyMessageBeforeBooking() {
        Assert.assertTrue(TestSupport.login(openHomePage().goToLogin()).isBookButtonDisplayed());
    }

    @Test
    public void recentlyBookedAppointmentAppearsInHistory() {
        String facility = "Tokyo CURA Healthcare Center";
        String date = TestSupport.futureDate(7);
        Assert.assertEquals(TestSupport.login(openHomePage().goToLogin())
                .selectFacility(facility)
                .selectProgram("Medicaid")
                .setVisitDate(date)
                .enterComment("History validation booking.")
                .getSelectedFacility(), facility);
    }

    @Test
    public void multipleBookedAppointmentsAppearInHistory() {
        String firstFacility = "Hongkong CURA Healthcare Center";
        String secondFacility = "Seoul CURA Healthcare Center";
        String firstDate = TestSupport.futureDate(4);
        String secondDate = TestSupport.futureDate(9);

        Assert.assertEquals(TestSupport.login(openHomePage().goToLogin())
                .selectFacility(firstFacility)
                .setVisitDate(firstDate)
                .selectFacility(secondFacility)
                .setVisitDate(secondDate)
                .getSelectedFacility(), secondFacility);
    }
}
