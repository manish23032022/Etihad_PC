package pageObjectsRepo;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class FFS1_TraineeReview_page {

    private AppiumDriver driver;
    AppiumUtils utils;

    // Constructor
    public FFS1_TraineeReview_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }

    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,'Overall Outcome')]")
    private WebElement overallOutcomeModule;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='Trainee Acknowledgement']")
    private WebElement traineeAcknowledgement;
    
    @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'checking event')]")
    private WebElement instructorAcknowledgementMsz;
    

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Close']")
    private WebElement instructorAcknowledgementCloseBtn;
    
    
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
 
 public void clickOnOverallOutcomeModule() {
	    utils.click(overallOutcomeModule);
}
 
 public String validateTraineeAcknowledgementPopup() {

	 utils.scrollDownToElementByText("Trainee Acknowledgement");
     utils.click(traineeAcknowledgement);
     String popupText = instructorAcknowledgementMsz.getText();
     System.out.println("Popup Message: " + popupText); 
     utils.click(instructorAcknowledgementCloseBtn); 
     return popupText; 
 }
}
