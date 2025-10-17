package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Day2_Grading_Complete_page {

	private AppiumDriver driver;
    AppiumUtils utils;
    
    

    public Day2_Grading_Complete_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"Ok\"]")
    private WebElement Acknowledgement_Completed_ok;
    
    @FindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Complete Grading')]")
    private WebElement Complete_Grading;
    
    
    
    public void clickAcknowledgement_Completed_ok(){
 	    utils.click(Acknowledgement_Completed_ok);
 	}
    
    public void clickComplete_Grading(){
 	    utils.click(Complete_Grading);
 	}
    
}
