package Framework.TestComponents;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import Framework.resources.ExtentReportsNG;

public class Listeners extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentReportsNG.config();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed");
        ExtentTest test = extentTest.get();
        if (test == null) {
            System.out.println("ExtentTest is null — creating fallback test entry.");
            test = extent.createTest(result.getMethod().getMethodName());
            extentTest.set(test);
        }

        WebDriver driver = null;
        try {
            // Access the 'driver' field from the parent class (BaseTest)
            Object testClass = result.getInstance();
            driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getSuperclass()
                    .getDeclaredField("driver")
                    .get(testClass);
        } catch (Exception e) {
            System.out.println("Unable to access WebDriver: " + e.getMessage());
        }

        String screenshotPath = null;
        if (driver != null) {
            try {
                BaseTest base = new BaseTest();
                screenshotPath = base.getScreenshot(result.getMethod().getMethodName(), driver);
                test.addScreenCaptureFromPath(screenshotPath, result.getMethod().getMethodName());
                test.fail(result.getThrowable());
                System.out.println("Screenshot captured at: " + screenshotPath);
            } catch (IOException e) {
                System.out.println("Screenshot capture failed: " + e.getMessage());
            }
        } else {
            System.out.println("Screenshot skipped — WebDriver instance is null.");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
    /*    ExtentTest test = extentTest.get();
        if (test == null) {
            System.out.println("ExtentTest is null — creating fallback test entry.");
            test = extent.createTest(result.getMethod().getMethodName());
            extentTest.set(test);
        }

        WebDriver driver = null;
        try {
            // Access the 'driver' field from the parent class (BaseTest)
            Object testClass = result.getInstance();
            driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getSuperclass()
                    .getDeclaredField("driver")
                    .get(testClass);
        } catch (Exception e) {
            System.out.println("Unable to access WebDriver: " + e.getMessage());
        }

        String screenshotPath = null;
        if (driver != null) {
            try {
                BaseTest base = new BaseTest();
                screenshotPath = base.getScreenshot(result.getMethod().getMethodName(), driver);
                test.addScreenCaptureFromPath(screenshotPath, result.getMethod().getMethodName());
                test.fail(result.getThrowable());
                System.out.println("Screenshot captured at: " + screenshotPath);
            } catch (IOException e) {
                System.out.println("Screenshot capture failed: " + e.getMessage());
            }
        } else {
            System.out.println("Screenshot skipped — WebDriver instance is null.");
        }		*/
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
