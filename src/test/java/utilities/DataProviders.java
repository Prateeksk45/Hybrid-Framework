package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {
        String path = ".\\testData\\LoginData.xlsx";

        ExcelUtility xlutil = new ExcelUtility(path, "Sheet1");

        int totalRows = xlutil.getRowCount();
        int totalCols = xlutil.getColumnCount(1); // assuming data starts from row 1

        String[][] loginData = new String[totalRows][totalCols];

        for (int i = 1; i <= totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                loginData[i - 1][j] = xlutil.getCellData(i, j);
            }
        }

        return loginData;
    }
}
