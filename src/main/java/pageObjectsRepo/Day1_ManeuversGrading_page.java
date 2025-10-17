package pageObjectsRepo;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Day1_ManeuversGrading_page {
	
	private AppiumDriver driver;
    AppiumUtils utils;
    
	 public Day1_ManeuversGrading_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }
	 
	 @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'EVALUATION PHASE GRADING')])[1]")
	    private WebElement LHS_Evaluation_phase_grading;
	    
	    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'EVALUATION PHASE GRADING')])[2]")
	    private WebElement RHS_Evaluation_phase_grading;
	    
	    
	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,'MANEUVERS VALIDATION GRADING')]")
	    private WebElement maneuverGrading;
	    
	    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'MANEUVERS VALIDATION GRADING')])[1]")
	    private WebElement LHSmaneuverGrading;
	    
	    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'MANEUVERS VALIDATION GRADING')])[2]")
	    private WebElement RHSmaneuverGrading;
	    
	    @FindBy(xpath = "((//XCUIElementTypeOther[contains(@name,'MANEUVERS VALIDATION GRADING ')])[1]/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'Engine Failure')])[1]")
	    private WebElement LHS_maneuver_EngineFailure;
	    
	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'PRO')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement LHS_maneuver_Pro_grade_response;
	    
	    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value='0'])[2]")
	    private WebElement Pro_5_Alert_LHS_Maneuver;     //OB_Select
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name='DONE']")
	    private WebElement Pro_5_Alert_Done_LHS_Maneuver;
	    
	    
	    @FindBy(xpath = "(//XCUIElementTypeOther[contains(@name,'MANEUVERS VALIDATION GRADING ')])[2]/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'Engine Failure')]")
	    private WebElement RHS_maneuver_EngineFailure;
	    
	    
	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'FPA')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement RHS_maneuver_Fpa_grade_response;
	    
	    
	    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value='0'])[3]")
	    private WebElement Fpa_5_Alert_RHS_Maneuver;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name='DONE']")
	    private WebElement Fpa_5_Alert_Done_RHS_Maneuver;
	    
	    
	     @FindBy(xpath = "//XCUIElementTypeButton[@name='Save and Next']")
	     private WebElement SaveAndNext;
	    
	     public void clickPro_5_Alert_LHS_Maneuver() {
		 	   Pro_5_Alert_LHS_Maneuver.click();
		 	   
		     }
	     
	     public void clickPro_5_Alert_Done_LHS_Maneuver() {
	    	 Pro_5_Alert_Done_LHS_Maneuver.click();
		 	   
		     }
	     
	     public void clickFpa_5_Alert_RHS_Maneuver() {
	    	 Fpa_5_Alert_RHS_Maneuver.click();
		 	   
		     }
	     
	     public void clickFpa_5_Alert_Done_RHS_Maneuver() {
	    	 Fpa_5_Alert_Done_RHS_Maneuver.click();
		 	   
		     }
	     
	     
	    public void scroll() {
	 	   utils.scrollDownToElementByText("MANEUVERS VALIDATION GRADING");
	     	
	     }
	    
	    public void clickLHS_Maneuver() {
		 	   LHSmaneuverGrading.click();
		     	
		     }
	    public void clickRHS_Maneuver() {
		 	   RHSmaneuverGrading.click();
		 	   utils.scrollUp(200);
		     }
	    
	    public void clickLHS_EngineFailure() {
		 	   LHS_maneuver_EngineFailure.click();
		 	   
		     }
	    
	    public void clickToLHS_maneuver5() {
		   	   // utils.scrollToElementByText("MANEUVERS VALIDATION GRADING +");
		   	    utils.clickOnSegment(driver,LHS_maneuver_Pro_grade_response,5);
		   	}
	    
	    public void clickRHS_EngineFaulure() {
		 	   RHS_maneuver_EngineFailure.click();
		 	   
		     }
	    
	    public void clickToRHS_maneuver5() {
	    	   // utils.scrollToElementByText("MANEUVERS VALIDATION GRADING +");
	    	    utils.clickOnSegment(driver,RHS_maneuver_Fpa_grade_response,5);
	    	}
	    
	   public void scrollAndClickSaveAndNext() {
		   utils.scrollDownToElementByText("Save and Next");
		   utils.click(SaveAndNext);
	    }
	   
	     @FindBy(xpath = "//XCUIElementTypeButton[@name='Discard']")
	     public WebElement discardBtn;

	     @FindBy(xpath = "//XCUIElementTypeButton[@name='YES']")
	     public WebElement yesBtn;
	     
	     public void clickOnDiscardBtn() throws InterruptedException {
	    	    
	    	        utils.scrollToText("Discard");
	    	        discardBtn.click();
	    	        yesBtn.click();
	    	        Thread.sleep(5000);
	     }

	     
	     public void clickLHS_Evaluation_phase_grading() {
	  	   LHS_Evaluation_phase_grading.click();
	      }
	     
	     public void clickRHS_Evaluation_phase_grading() {
	  	   RHS_Evaluation_phase_grading.click();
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
	    
	   
	    
	    public void completeManeuverGrading() throws InterruptedException {

	        
	        clickLHS_Maneuver();
	        Thread.sleep(5000);
	        clickRHS_Maneuver();
	        Thread.sleep(5000);
	        
	       clickLHS_EngineFailure();
	         Thread.sleep(5000);
	       clickToLHS_maneuver5();
	        Thread.sleep(5000);
	        clickPro_5_Alert_LHS_Maneuver();
	        Thread.sleep(5000);
	        clickPro_5_Alert_Done_LHS_Maneuver();
	        
	        Thread.sleep(5000);
	        clickRHS_EngineFaulure();
	        Thread.sleep(5000);
	        clickToRHS_maneuver5();
	        Thread.sleep(5000);
	        clickFpa_5_Alert_RHS_Maneuver();
	        Thread.sleep(5000);
	        clickFpa_5_Alert_Done_RHS_Maneuver();
	        
	        Thread.sleep(5000);
	        clickLHS_Maneuver();
	        Thread.sleep(5000);
	        clickRHS_Maneuver();
	        
	        
	        Thread.sleep(5000);
	        scrollAndClickSaveAndNext();
	        Thread.sleep(5000);
	        
	    }

}
