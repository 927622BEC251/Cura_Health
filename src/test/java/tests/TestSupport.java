package tests;

import constants.FrameworkConstants;
import pages.AppointmentPage;
import pages.LoginPage;
import utilities.ConfigReader;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

final class TestSupport {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(FrameworkConstants.DATE_FORMAT);

    private TestSupport() {
    }

    static String futureDate(int daysFromToday) {
        return LocalDate.now().plusDays(daysFromToday).format(FORMATTER);
    }

    static String pastDate() {
        return LocalDate.now().minusDays(2).format(FORMATTER);
    }

    static AppointmentPage login(LoginPage loginPage) {
        return loginPage.loginAs(ConfigReader.getUsername(), ConfigReader.getPassword());
    }

}
