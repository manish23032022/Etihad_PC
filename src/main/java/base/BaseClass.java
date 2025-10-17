package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import pageObjectsRepo.LoginPage;
import utilis.PropertiesClass;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Base64;
import java.util.Date;

public class BaseClass {

    public AppiumDriver driver;
    public LoginPage login;
    public static ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        ExtentReports extent = ExtentManager.getReporter();
        extent.setSystemInfo("App", PropertiesClass.getProperty("etihad"));
        extent.setSystemInfo("Environment", PropertiesClass.getProperty("QA"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
    }

    @BeforeTest
    public void setUp() throws Exception {
        try {
            System.out.println("[INFO] inside beforeTest");
            driver = MobileDriverManager.getInstance();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

            ExtentTest setupTest = ExtentManager.startTest("Precondition", "Initial test environment setup");

            login = new LoginPage(driver);

            setupTest.log(Status.INFO, "Logging in with username: " + PropertiesClass.getProperty("username"));
            Thread.sleep(4000);
            login.enterUsername(PropertiesClass.getProperty("username"));
            login.enterPassword(PropertiesClass.getProperty("password"));
            login.clickLoginButton();
            login.ClickAuthenticButton();
            login.SelectAuthenticSecurity();
            login.enterAuthentic(PropertiesClass.getProperty("securityAnswer"));
            login.ClickVerifyButton();

            setupTest.log(Status.INFO, "Login successful");

            ExtentManager.endTest();
            ExtentManager.removeTest();

        } catch (Exception e) {
            if (test != null) {
                test.log(Status.FAIL, "Setup failed: " + e.getMessage());
            }
            ExtentManager.endTest();
            ExtentManager.removeTest();
            throw e;
        }
    }


    @BeforeMethod
    public void beforeMethod(Method method) {
        String testName = method.getName();
        String testDesc = method.getAnnotation(Test.class).description();
        test = ExtentManager.startTest(testName, testDesc);

        System.out.println("[TEST STARTED] " + testName + " - " + testDesc);

        // Start screen recording
        startScreenRecording();
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {

        String testName = result.getName();
        String videoPath = stopScreenRecording(testName);

        switch (result.getStatus()) {
            case ITestResult.FAILURE:
                test.log(Status.FAIL, "❌ Test Case Failed: " + testName);
                test.log(Status.FAIL, result.getThrowable());

                try {
                    String screenshotPath = captureScreenshot(testName);
                    test.fail("📸 Screenshot:");
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception e) {
                    test.warning("⚠️ Failed to capture screenshot: " + e.getMessage());
                }
                break;

            case ITestResult.SKIP:
                test.log(Status.SKIP, "⏭️ Test Case Skipped: " + testName);
                break;

            case ITestResult.SUCCESS:
                test.log(Status.PASS, "✅ Test Case Passed: " + testName);
                break;
        }

        if (!videoPath.isEmpty()) {
            test.log(Status.INFO, "🎥 <a href='" + videoPath + "' target='_blank'>Click to view screen recording</a>");
        }

        System.out.println("[TEST ENDED] " + testName + " - Status: " + result.getStatus());

        ExtentManager.endTest();
        ExtentManager.removeTest();
    }

    @AfterTest
    public void tearDown() {
        try {
            if (driver != null) {
                MobileDriverManager.quitDriver();
                System.out.println("[INFO] Driver closed successfully.");
            }
        } catch (Exception e) {
            System.err.println("[ERROR] Error while quitting driver: " + e.getMessage());
        }
    }

    @AfterSuite
    public void afterSuite() {
        ExtentManager.getReporter().flush();
        System.out.println("[INFO] Test suite execution completed. Report flushed.");
    }

    public String captureScreenshot(String screenshotName) {
        try {
            String directoryPath = System.getProperty("user.dir") + "/test-output/ExtentReport/screenshots/";
            Path directory = Paths.get(directoryPath);
            if (!Files.exists(directory)) {
                Files.createDirectories(directory);
            }

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = screenshotName + "_" + timestamp + ".png";
            Path filePath = directory.resolve(fileName);

            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            Files.copy(srcFile.toPath(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return "screenshots/" + fileName;

        } catch (IOException | ClassCastException e) {
            System.err.println("[ERROR] Failed to capture screenshot: " + e.getMessage());
            return "";
        }
    }

    public void startScreenRecording() {
        try {
            ((IOSDriver) driver).startRecordingScreen();
        } catch (Exception e) {
            System.err.println("[ERROR] Failed to start screen recording: " + e.getMessage());
        }
    }

    public String stopScreenRecording(String testName) {
        try {
            String media = ((IOSDriver) driver).stopRecordingScreen(); // base64 string
            byte[] video = Base64.getDecoder().decode(media);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String directoryPath = System.getProperty("user.dir") + "/test-output/ExtentReport/screenRecordings/";
            File dir = new File(directoryPath);
            if (!dir.exists()) dir.mkdirs();

            String filePath = directoryPath + testName + "_" + timestamp + ".mp4";
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                fos.write(video);
            }

            return "screenRecordings/" + testName + "_" + timestamp + ".mp4";
        } catch (Exception e) {
            System.err.println("[ERROR] Failed to stop screen recording: " + e.getMessage());
            return "";
        }
    }

    // ✅ Updated log methods: prints to both console and report
    public void logInfo(String message) {
        System.out.println("[INFO] " + message);
        if (test != null) test.log(Status.INFO, message);
    }

    public void logPass(String message) {
        System.out.println("[PASS] " + message);
        if (test != null) test.log(Status.PASS, message);
    }

    public void logFail(String message) {
        System.out.println("[FAIL] " + message);
        if (test != null) test.log(Status.FAIL, message);
    }

    public void logWarning(String message) {
        System.out.println("[WARN] " + message);
        if (test != null) test.log(Status.WARNING, message);
    }
}
