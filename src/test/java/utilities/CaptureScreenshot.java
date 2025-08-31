//package utilities;
//
//import java.io.File;
//import java.io.IOException;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.io.FileHandler;
//
//import testCases.BaseClass;
//
//public class CaptureScreenshot extends BaseClass {
//
//    public static void takeScreenshot(String testName) throws IOException {
//        TakesScreenshot ts = (TakesScreenshot)driver;  // driver is static in BaseClass
//        File src = ts.getScreenshotAs(OutputType.FILE);
//        File target = new File("./screenshots/" + testName + ".png");
//        FileHandler.copy(src, target);
//        System.out.println("📸 Screenshot saved for failed test: " + target.getAbsolutePath());
//    }
//}

package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureScreenshot {

    public static String takeScreenshot(WebDriver driver, String testName) throws IOException {
        // Add timestamp to avoid overwrite
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        // Create folder if not exists
        File folder = new File("./screenshots/");
        if (!folder.exists()) {
            folder.mkdir();
        }

        File target = new File("./screenshots/" + testName + "_" + timestamp + ".png");
        FileHandler.copy(src, target);

        System.out.println("📸 Screenshot saved: " + target.getAbsolutePath());
        return target.getAbsolutePath();
    }
}


