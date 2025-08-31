package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testCases.BaseClass;
import utilities.CaptureScreenshot;

public class TestListeners extends BaseClass implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            String testName = result.getName(); // failed test name
            CaptureScreenshot.takeScreenshot(driver, testName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }}