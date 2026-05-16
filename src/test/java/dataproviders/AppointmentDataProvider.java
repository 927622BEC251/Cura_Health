package dataproviders;

import constants.FrameworkConstants;
import org.testng.annotations.DataProvider;
import utilities.JsonUtils;

import java.util.List;
import java.util.Map;

public final class AppointmentDataProvider {
    private AppointmentDataProvider() {
    }

    @DataProvider(name = "primaryAppointment")
    public static Object[][] primaryAppointment() {
        return appointmentByIndex(0);
    }

    @DataProvider(name = "admissionAppointment")
    public static Object[][] admissionAppointment() {
        return appointmentByIndex(1);
    }

    @DataProvider(name = "alternateAppointment")
    public static Object[][] alternateAppointment() {
        return appointmentByIndex(2);
    }

    private static Object[][] appointmentByIndex(int index) {
        List<Map<String, Object>> appointments = JsonUtils.readArray(FrameworkConstants.APPOINTMENT_DATA_JSON);
        Map<String, Object> data = appointments.get(index);
        return new Object[][]{{
                data.get("facility"),
                data.get("program"),
                data.get("admission"),
                data.get("daysFromToday"),
                data.get("comment")
        }};
    }
}
