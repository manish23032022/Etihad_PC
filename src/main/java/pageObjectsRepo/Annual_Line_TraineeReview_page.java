package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Annual_Line_TraineeReview_page {
	
	 private AppiumDriver driver;
	    AppiumUtils utils;

	    // Constructor
	    public Annual_Line_TraineeReview_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }
	    

	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,'Overall Outcome')]")
	    private WebElement overallOutcomeModule;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name='Trainee Acknowledgement']")
	     private WebElement TraineeAcknowlegement;
	    

	    @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'checking event')]")
	    private WebElement instructorAcknowledgementMsz;
	    

	    @FindBy(xpath = "//XCUIElementTypeButton[@name='Close']")
	    private WebElement instructorAcknowledgementCloseBtn;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"Submit\"]")
	     private WebElement submit;
	    

	    @FindBy(xpath ="//XCUIElementTypeButton[@name='Ok']")
	    private WebElement okButton;
	  
	    
	    public void scrollAndTraineeAcknowledgement() {
			   utils.scrollDownToElementByText("Trainee Acknowledgement");
			   utils.click(TraineeAcknowlegement);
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
     utils.click(TraineeAcknowlegement);
     String popupText = instructorAcknowledgementMsz.getText(); 
     System.out.println("Popup Message: " + popupText); 
     utils.click(instructorAcknowledgementCloseBtn); 
     return popupText; 

}
}