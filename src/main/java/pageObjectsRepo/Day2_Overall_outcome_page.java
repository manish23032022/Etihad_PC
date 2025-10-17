package pageObjectsRepo;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;


public class Day2_Overall_outcome_page {
	 private AppiumDriver driver;
	    AppiumUtils utils;
	    
	    

	    public Day2_Overall_outcome_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }
	        
	        @FindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"COMPETENT\"])[1]")
	        private WebElement LHS_OVERALL_Assessment_Competent;
	        
	        @FindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"COMPETENT\"])[2]")
	        private WebElement RHS_OVERALL_Assessment_Competent;
	        
	        @FindBy(xpath = "//XCUIElementTypeButton[@name='Save and Next']")
	        private WebElement SaveAndNext;
	        
	        @FindBy(xpath = "//XCUIElementTypeButton[@name='YES']")
	        private WebElement Confirm_default_grade3;
	        
	        public void clickLHS_Overall_Assessment_Compotent(){
	     	    utils.click(LHS_OVERALL_Assessment_Competent);
	     	}
	        
	        public void clickRHS_Overall_Assessment_Compotent(){
	     	    utils.click(RHS_OVERALL_Assessment_Competent);
	     	}
	        
	        public void clickSaveAndNextButton(){
	     	   utils.scrollToText("Save and Next");
	     	    utils.tapOnElementUsingCenterCordinate(SaveAndNext);
	     	}
	        
	        public void clickConfirm_default_grade(){
	     	    utils.click(Confirm_default_grade3);
	     	}
	        
	        @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[6]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
		      private List<WebElement> leftSideAllOverallGrades;
		      
		      @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[11]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
		      private List<WebElement> rightSideAllOverallGrades;
		      
		      public void gradeAllLHS() throws InterruptedException {
		          for (WebElement grade : leftSideAllOverallGrades) {
		              utils.clickOnSegment(driver,grade, 4);
		              
		          }
		          
		      }

		      public void gradeAllRHS() throws InterruptedException {
		          for (WebElement grade : rightSideAllOverallGrades) {
		             
		              utils.clickOnSegment(driver,grade, 4);
		          }
		      }
		      
		      public void gradeChangeAllLHS() throws InterruptedException {
		          for (WebElement grade : leftSideAllOverallGrades) {
		              utils.clickOnSegment(driver,grade, 4);
		              
		          }
		          
		      }

		      public void gradeChangeAllRHS() throws InterruptedException {
		          for (WebElement grade : rightSideAllOverallGrades) {
		             
		              utils.clickOnSegment(driver,grade, 4);
		          }
		      }

		      public  void clickOnSegment(AppiumDriver driver, WebElement element, int indexToClick) {
		          if (indexToClick < 0 || indexToClick > 6) {
		              throw new IllegalArgumentException("Index must be between 0 and 5");
		          }

		          // Get element location and size
		          int startX = element.getLocation().getX();
		          int startY = element.getLocation().getY();
		          int elementWidth = element.getSize().getWidth();
		          int elementHeight = element.getSize().getHeight();

		          // Calculate width of each segment
		          int segmentWidth = elementWidth / 7;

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
		      

		      @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"You must select 'OVERALL ASSESSMENT'\"]")
		      private WebElement popUpOverallAssessment;
		      

		      @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
		      private WebElement okAlertPopup;
		      
		      public String getPopupMessageAndDismiss() {
		          String msg = popUpOverallAssessment.getText();
		          okAlertPopup.click();
		          return msg;
		      }
		      

	        
}
