package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AppointmentPage extends BasePage {
    private final By facilitySelect = By.id("combo_facility");
    private final By admissionCheckbox = By.id("chk_hospotal_readmission");
    private final By medicareRadio = By.id("radio_program_medicare");
    private final By medicaidRadio = By.id("radio_program_medicaid");
    private final By noneRadio = By.id("radio_program_none");
    private final By visitDateInput = By.id("txt_visit_date");
    private final By commentInput = By.id("txt_comment");
    private final By bookAppointmentButton = By.id("btn-book-appointment");
    private final By heading = By.cssSelector("h2");

    public AppointmentPage(WebDriver driver) {
        super(driver);
    }

    public AppointmentPage selectFacility(String facility) {
        logger.info("Selecting facility {}", facility);
        selectByVisibleText(facilitySelect, facility);
        return this;
    }

    public AppointmentPage setAdmission(boolean admission) {
        setCheckbox(admissionCheckbox, admission);
        return this;
    }

    public AppointmentPage selectProgram(String program) {
        switch (program.toLowerCase()) {
            case "medicaid" -> click(medicaidRadio);
            case "none" -> click(noneRadio);
            default -> click(medicareRadio);
        }
        return this;
    }

    public AppointmentPage setVisitDate(String date) {
        setDateWithJavaScript(visitDateInput, date);
        return this;
    }

    public AppointmentPage enterComment(String comment) {
        type(commentInput, comment);
        return this;
    }

    public ConfirmationPage book() {
        click(bookAppointmentButton);
        return new ConfirmationPage(driver);
    }

    public ConfirmationPage bookAppointment(String facility, boolean admission, String program, String date, String comment) {
        return selectFacility(facility)
                .setAdmission(admission)
                .selectProgram(program)
                .setVisitDate(date)
                .enterComment(comment)
                .book();
    }

    public String getSelectedFacility() {
        return selectedText(facilitySelect);
    }

    public String getVisitDateValue() {
        return valueOf(visitDateInput);
    }

    public String getCommentValue() {
        return valueOf(commentInput);
    }

    public boolean isBookButtonDisplayed() {
        return isDisplayed(bookAppointmentButton);
    }

    public boolean isLoaded() {
        return textOf(heading).contains("Make Appointment") && isDisplayed(facilitySelect);
    }
}
