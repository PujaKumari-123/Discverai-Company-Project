package OrangeHRM.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() {
        return ExcelUtil.getData("src/test/resources/testdata.xlsx", "login");
    }
}	