package utilis;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.PointerInput.Origin;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;

import io.appium.java_client.TouchAction;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.remote.RemoteWebDriver;
import io.appium.java_client.TouchAction;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppiumUtils {
	private static  final int SCROLL_MAX_ATTEMPTS=8;
    private AppiumDriver driver;
    private WebDriverWait wait;

    public AppiumUtils(AppiumDriver driver) {
		// TODO Auto-generated constructor stub
    	this.driver=driver;
	}

    public WebElement waitForElement(WebElement locator) {
    	wait =new WebDriverWait(driver,Duration.ofSeconds(10));
        return (WebElement) wait.until(ExpectedConditions.visibilityOf(locator));
    }

    public void click(WebElement locator) {
        waitForElement(locator).click();
    }
    

    
    public void sendKeys(WebElement locator, String text) {
        WebElement element = waitForElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    public boolean isElementDisplayed(WebElement locator) {
        try {
            return locator.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public String getElementText(WebElement locator) {
        return waitForElement(locator).getText();
    }

    public void scrollToText(String text) {
        HashMap<String, Object> scrollObject = new HashMap<>();
        scrollObject.put("direction", "down");
        scrollObject.put("predicateString", "label == '" + text + "'");

        try {
            driver.executeScript("mobile: scroll", scrollObject);
        } catch (Exception e) {
            System.out.println("Unable to scroll to text: " + text);
            e.printStackTrace();
        }
    }

    public void tapElement(WebElement locator) {
      //  waitForElement(locator).click(); // Simplified tap for most cases
    }
    public void tapOnElementUsingCenterCordinate(WebElement element) {
    	Point location = element.getLocation();
    	int centerX = location.getX() + (element.getSize().getWidth() / 2);
    	int centerY = location.getY() + (element.getSize().getHeight() / 2);

    	// Create finger input
    	PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    	Sequence tap = new Sequence(finger, 1);

    	tap.addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), centerX, centerY));
    	tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    	tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    	// Perform the tap action
    	((RemoteWebDriver) driver).perform(Arrays.asList(tap));
    }
    
    public void clickOnSegment1(AppiumDriver driver, WebElement element, int indexToClick) {
		// TODO Auto-generated method stub
		
	}
    
    public  void clickOnSegment(AppiumDriver driver, WebElement element, int indexToClick) {
        if (indexToClick < 0 || indexToClick > 5) {
            throw new IllegalArgumentException("Index must be between 0 and 5");
        }

        // Get element location and size
        int startX = element.getLocation().getX();
        int startY = element.getLocation().getY();
        int elementWidth = element.getSize().getWidth();
        int elementHeight = element.getSize().getHeight();

        // Calculate width of each segment
        int segmentWidth = elementWidth / 6;

        // Calculate click position (center of the target segment)
        int clickX = startX + segmentWidth * indexToClick + segmentWidth / 2;
        int clickY = startY + elementHeight / 2;

        // Create W3C touch action
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ofMillis(0),
                PointerInput.Origin.viewport(), clickX, clickY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((RemoteWebDriver) driver).perform(Arrays.asList(tap));
    }
    
    
    public void scrollUpToElementByText(String visibleText) {
        HashMap<String, Object> scrollObject = new HashMap<>();
        scrollObject.put("predicateString", "label == '" + visibleText + "'");
        scrollObject.put("direction", "up");
        try {
            driver.executeScript("mobile: scroll", scrollObject);
        } catch (Exception e) {
            System.out.println("Failed to scroll up to: " + visibleText);
        }
    }

    public void scrollUp(int amountToSwipe) {
    	PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        // Define start (bottom) and end (top) Y-coordinates for swipe
        int startX = 200; // center X (adjust based on screen size)
        int startY = 600; // swipe start (near bottom)
        int endY = amountToSwipe;   // swipe end (near top)

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
        
    }
    public void scrollDown(int amountToSwipe) {
    	PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        // Define start (bottom) and end (top) Y-coordinates for swipe
        int startX = 200; // center X (adjust based on screen size)
        int startY = 200; // swipe start (near bottom)
        int endY = amountToSwipe;   // swipe end (near top)

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
        
    }
    
    public void scrollToElementIOS(String elementLabel) {
        Map<String, Object> scrollObject = new HashMap<>();
        scrollObject.put("direction", "down");
        scrollObject.put("predicateString", "label == '" + elementLabel + "'");
        scrollObject.put("toVisible", true);
        ((IOSDriver) driver).executeScript("mobile: scroll", scrollObject);
    }

    
    public void scrollDown2(AppiumDriver driver, int amountToSwipe) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        int startX = 200; // center X — adjust if needed
        int startY = 200; // swipe start
        int endY = amountToSwipe; // swipe end

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }


    public boolean isElementDisplayed(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void scrollToElement(WebElement element) {
        int maxScrolls = 5; // safety limit
        int count = 0;

        while (count < maxScrolls) {
            try {
                if (element.isDisplayed()) {
                    System.out.println("Element is visible: " + element);
                    break;
                }
            } catch (Exception e) {
                // element not visible yet
            }

            // Perform a swipe down if not visible
            Dimension size = driver.manage().window().getSize();
            int startX = size.width / 2;
            int startY = (int) (size.height * 0.7);
            int endY = (int) (size.height * 0.3);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), startX, startY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), Origin.viewport(), startX, endY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));
            count++;
        }
    }

    
    public void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8); // start near bottom
        int endY = (int) (size.height * 0.3);   // end near top

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }

    
    public void swipeDown() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.3);   // top part
        int endY   = (int) (size.height * 0.8);   // bottom part

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        // finger goes to start position
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        // swipe to end position
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    public void scrollToTop() {
    	for(int i=1;i<=4;i++) {
    		swipeDown();
    	}}
    
    public void scrollDownToElementByText(String visibleText) {
		// Use starts-with to match elements whose name begins with visibleText,
		// ignoring trailing chars
		By locator = By.xpath("//*[starts-with(@name, '" + visibleText + "')]");
 
		for (int i = 0; i < SCROLL_MAX_ATTEMPTS; i++) {
			if (isElementDisplayed(locator, 1)) {
				return;
			}
			scrollToText(visibleText);
			try {
				Thread.sleep(200);
			} catch (InterruptedException ignored) {
			}
		}
		System.err.println("Element with text starting with '" + visibleText + "' not found after scrolling.");
	}
}
