package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Day1_TraineeReview_page {
	private AppiumDriver driver;
    AppiumUtils utils;

    // Constructor
    public Day1_TraineeReview_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='Trainee Acknowledgement']")
    private WebElement traineeAcknowledgement;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='Submit']")
    private WebElement submit;
    
    @FindBy(xpath ="//XCUIElementTypeButton[@name='Ok']")
    private WebElement okButton;
    
    public void scrollAndTraineeAcknowledgement() {
		   utils.scrollDownToElementByText(traineeAcknowledgement.getText());
		   utils.click(traineeAcknowledgement);
	    }
 
 public void clickSubmit() {
		    utils.click(submit);
	    }
 public void clickOnOkButton() {
	    utils.click(okButton);
 }

}
