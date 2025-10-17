package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import java.time.Duration;

public class MobileDriverManager {

	// The WebDriver instance (for iOS in this case)
	private static AppiumDriver driver;

	// Private constructor to prevent instantiation from outside
	private MobileDriverManager() {
	}

	// Public method to provide access to the Singleton instance
	public static AppiumDriver getInstance() {

		if (driver == null) {
			driver = getDriver();
		}
		return driver;

	}

	// Method to initialize the iOS driver
	public static AppiumDriver getDriver() {
		System.out.println("initiating driver");
			try {
				// Set up DesiredCapabilities for iOS
				XCUITestOptions options = new XCUITestOptions();
	            options.setPlatformName("iOS");
	            options.setAutomationName("XCUITest");
	            options.setDeviceName("iPhone 14"); // Replace with your actual device/simulator name
	            options.setPlatformVersion("17.4"); // Replace with actual iOS version
	            options.setUdid("F31B96EA-1B34-4678-ABE9-5336C16AFC83");
	            options.setBundleId("com.etihad.xm.igradePPE12042022");
	          //  options.setNoReset(true);
	         //   options.setUseNewWDA(true);
	            options.setWdaLaunchTimeout(Duration.ofSeconds(20));

	            driver = new IOSDriver(new URL("http://127.0.0.1:4723/"), options);
			} catch (Exception e) {
				e.printStackTrace();
			}
		return driver;
	}

	// Method to quit the driver and clean up
	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
