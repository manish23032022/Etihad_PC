package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class DiscardBtn_page {
	
	 private AppiumDriver driver;
	    AppiumUtils utils;

	    // Constructor
	    public DiscardBtn_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }

 @FindBy(xpath = "//XCUIElementTypeButton[@name='Discard']")
 public WebElement discardBtn;

 @FindBy(xpath = "//XCUIElementTypeButton[@name='YES']")
 public WebElement yesBtn;
 
 public void clickOnDiscardBtn(boolean retryIfNeeded) {
	    try {
	        utils.scrollDownToElementByText("Discard");
	        discardBtn.click();
	        Thread.sleep(500);

	        try {
	            if (yesBtn.isDisplayed()) {
	                yesBtn.click();
	                System.out.println("[INFO] First 'Yes' clicked.");
	            }
	        } catch (Exception e) {
	        }

	        if (retryIfNeeded) {
	            Thread.sleep(1000);
	            if (discardBtn.isDisplayed()) {
	                discardBtn.click();
	                Thread.sleep(500);
	                try {
	                    if (yesBtn.isDisplayed()) {
	                        yesBtn.click();
	                    }
	                } catch (Exception e) {
	                }
	            }
	        }

	        Thread.sleep(2000);
	    } catch (Exception e) {
	    }
	}

}
