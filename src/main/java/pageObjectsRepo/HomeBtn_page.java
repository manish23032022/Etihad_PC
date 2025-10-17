package pageObjectsRepo;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utilis.AppiumUtils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomeBtn_page {
	 private AppiumDriver driver;
	    AppiumUtils utils;

	    // Constructor
	    public HomeBtn_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }

    @FindBy(xpath = "//XCUIElementTypeOther[@name='EBT Form']/child::XCUIElementTypeOther[2]/XCUIElementTypeOther[1]/XCUIElementTypeLink/XCUIElementTypeStaticText")
    public WebElement homeBtn;

    public void clickHomeBtn() {
    	utils.click(homeBtn);
    	
    }
}
