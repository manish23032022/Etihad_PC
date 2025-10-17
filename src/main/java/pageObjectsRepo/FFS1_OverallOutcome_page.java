package pageObjectsRepo;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class FFS1_OverallOutcome_page {
	
	private AppiumDriver driver;
    AppiumUtils utils;

    // Constructor
    public FFS1_OverallOutcome_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }
    
    // ---------------- Locators ----------------
    

    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,'Overall Outcome')]")
    private WebElement overallOutcomeModule;
    
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'OVERALL COMPETENCY GRADING')])[1]")
    private WebElement leftSideOverallCompetencyGrading;
    
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'OVERALL COMPETENCY GRADING')])[2]")
    private WebElement rightSideOverallCompetencyGrading;
   
    @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[6]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
    private List<WebElement> leftSideAllOverallGrades;
    
    @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[11]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
    private List<WebElement> rightSideAllOverallGrades;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[@name='Competent'])[1]")
    private WebElement leftSideCompetent;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[@name='Completed'])[1]")
    private WebElement leftSideCompleted;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[@name='Competent'])[2]")
    private WebElement rightSideCompetent;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[@name='Completed'])[2]")
    private WebElement rightSideCompleted;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='Save and Next']")
    private WebElement saveAndNext;
    

    @FindBy(xpath ="//XCUIElementTypeStaticText[contains(@name,'OB')]")
    private WebElement oB_Alert;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='DONE']")
    private WebElement obAlertDoneBtn;
    

    

    @FindBy(xpath = "//XCUIElementTypeTextView")
    private WebElement additionalCommentVisibleText;
    
    @FindBy(xpath = "//XCUIElementTypeTextView")
    private WebElement additionalCommentTextBox;
    

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name=\"You must select 'OVERALL ASSESSMENT'\"]")
    private WebElement popUpOverallAssessment;
    

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
    private WebElement okAlertPopup;
    
    // ---------------- Actions ----------------
  
    
    public void scrollAndClickSaveAndNext() {
        utils.scrollDownToElementByText("Save and Next");
        utils.click(saveAndNext);
    }
    
    public void gradeAllLHS() throws InterruptedException {
        for (WebElement plus : leftSideAllOverallGrades) {
           
            Thread.sleep(500);
            utils.clickOnSegment(driver,plus, 4);
            
        }
        
        utils.click(leftSideCompetent);
        utils.click(leftSideCompleted);
        // collapse
        utils.click(leftSideOverallCompetencyGrading);
    }

    public void gradeAllRHS() throws InterruptedException {
        for (WebElement plus : rightSideAllOverallGrades) {
           
            Thread.sleep(500);
            utils.clickOnSegment(driver,plus, 4);
            
           
            
        }
        utils.click(rightSideCompetent);
        utils.click(rightSideCompleted);
        utils.click(rightSideOverallCompetencyGrading);
    }

    public void clickSaveAndNext() {
        utils.scrollDownToElementByText("Save and Next");
        utils.click(saveAndNext);
    }

    /**
     * Generic method to tap on a grade segment (0–6 or 0–3 depending on slider)
     */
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
    
    public void changeAllGrade() throws InterruptedException {
    	utils.click(leftSideOverallCompetencyGrading);
        for (WebElement plus : leftSideAllOverallGrades) {
          // utils.scrollToTop();
            Thread.sleep(500);
            utils.clickOnSegment(driver,plus, 5);
            utils.tapOnElementUsingCenterCordinate(oB_Alert);
    		obAlertDoneBtn.click();
        }
        
        }
    
    public void competencyBtnDisable() throws InterruptedException {
    	utils.click(leftSideOverallCompetencyGrading);
        for (WebElement plus : leftSideAllOverallGrades) {
          // utils.scrollToTop();
            Thread.sleep(500);
            utils.clickOnSegment(driver,plus, 1);
            utils.tapOnElementUsingCenterCordinate(oB_Alert);
            obAlertDoneBtn.click();
            utils.tapOnElementUsingCenterCordinate(okAlertPopup);
    		
        }
        
        }
    
    public void enterAdditionalComment(String message) {
        try {
            if (additionalCommentTextBox.isDisplayed() && additionalCommentTextBox.isEnabled()) {
                additionalCommentTextBox.clear(); 
                additionalCommentTextBox.sendKeys(message);
                utils.tapOnElementUsingCenterCordinate(overallOutcomeModule);
                System.out.println("[INFO] Entered comment: " + message);
            } else {
                System.out.println("[WARN] Additional Comment box is not visible or not enabled.");
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Failed to enter comment: " + e.getMessage());
        }
    }


    public String getPopupMessageAndDismiss() {
        String msg = popUpOverallAssessment.getText();
        okAlertPopup.click();
        return msg;
    }
    
}
