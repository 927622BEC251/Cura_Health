package dataproviders;

import constants.FrameworkConstants;
import org.testng.annotations.DataProvider;
import utilities.ConfigReader;
import utilities.JsonUtils;

import java.util.List;
import java.util.Map;

public final class LoginDataProvider {
    private LoginDataProvider() {
    }

    @DataProvider(name = "validLoginData")
    public static Object[][] validLoginData() {
        return new Object[][]{{ConfigReader.getUsername(), ConfigReader.getPassword()}};
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        List<Map<String, Object>> rows = JsonUtils.readArray(FrameworkConstants.LOGIN_DATA_JSON);
        Map<String, Object> invalid = rows.stream()
                .filter(row -> "invalidUser".equals(row.get("scenario")))
                .findFirst()
                .orElseThrow();
        return new Object[][]{{invalid.get("username"), invalid.get("password"), invalid.get("expected")}};
    }
}
