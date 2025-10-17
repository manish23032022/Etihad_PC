package pageObjectsRepo;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class FTD1_Grading_page {
	
	 private AppiumDriver driver;
	    AppiumUtils utils;

	    // Constructor
	    public FTD1_Grading_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }

	    // Left side "+" expand icons (column 1)
	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,' +')]")
	    private List<WebElement> leftExpandButtons;
	    
	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,' -')]")
	    private WebElement leftNegativeExpandButtons;
	    

	    @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
	    private List<WebElement> allgrade1to5;

	    // Right side "+" expand icons (column 2)
	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,' +')]")
	    private List<WebElement> rightExpandButtons;

	    // Grade bar element (appears after expand)
	    @FindBy(xpath = "//XCUIElementTypeOther[@name='EBT Form']//XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement gradeResponse;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name='Save and Next']")
	    private WebElement saveAndnextButton;

	    
	    public void clickOnSegment(AppiumDriver driver, WebElement element, int indexToClick) {
	        if (indexToClick < 0 || indexToClick > 6) {
	            throw new IllegalArgumentException("Index must be between 0 and 4");
	        }

	        int startX = element.getLocation().getX();
	        int startY = element.getLocation().getY();
	        int elementWidth = element.getSize().getWidth();
	        int elementHeight = element.getSize().getHeight();

	        int segmentWidth = elementWidth / 7;
	        int clickX = startX + segmentWidth * indexToClick + segmentWidth / 2;
	        int clickY = startY + elementHeight / 2;

	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	        Sequence tap = new Sequence(finger, 1);
	        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), clickX, clickY));
	        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        ((RemoteWebDriver) driver).perform(Arrays.asList(tap));
	    }

	   
	    public void expandAndApplyLeftSide4() throws InterruptedException {
	        for (WebElement expand : getLeftSidePlusButtons()) {
	            utils.scrollToElement(expand);
	            utils.click(expand);
	            Thread.sleep(1000);
	            for (WebElement gradeName : allgrade1to5) {
	                // utils.click(plus);
	                 Thread.sleep(500);
	                 // tap 5th segment (index=4)
	                 utils.clickOnSegment(driver,gradeName, 4);
	                 
	             }
	            
	        }
	        leftNegativeExpandButtons.click();
	    }

	    /**
	     * Expand all right-hand "+" icons and select "INCOMPLETE"
	     */
	    public void expandAndApplyRightSide4() throws InterruptedException {
	        for (WebElement expand : getRightSidePlusButtons()) {
	            utils.scrollToElement(expand);
	            utils.click(expand);
	            Thread.sleep(1000);
	            for (WebElement gradeName : allgrade1to5) {
	                // utils.click(plus);
	                 Thread.sleep(500);
	                 // tap 5th segment (index=4)
	                 utils.clickOnSegment(driver,gradeName, 4);
	                 
	             }
	        }
	    }

	    /**
	     * Master method: performs both LHS & RHS grading
	     */
	    public void completeFullGrading() throws InterruptedException {
	        // Perform all LHS first
	        expandAndApplyLeftSide4();

	        // Scroll back to top before switching to RHS
	        utils.scrollToTop();

	        // Perform all RHS
	        expandAndApplyRightSide4();
	    }
	    
	    public List<WebElement> getLeftSidePlusButtons() {
	        // Get screen width
	        int screenWidth = driver.manage().window().getSize().getWidth();
	        int halfScreen = screenWidth / 2;

	        // Find all "+" elements
	        List<WebElement> allPlusButtons = driver.findElements(
	                By.xpath("//XCUIElementTypeLink[contains(@name,'+')]"));

	        // Filter those whose x < half screen
	        List<WebElement> leftSideButtons = allPlusButtons.stream()
	                .filter(el -> el.getRect().getX() < halfScreen)
	                .collect(Collectors.toList());

	        return leftSideButtons;
	    }
	    
	    public List<WebElement> getRightSidePlusButtons() {
	        // Get screen width
	        int screenWidth = driver.manage().window().getSize().getWidth();
	        int halfScreen = screenWidth / 2;

	        // Find all "+" elements
	        List<WebElement> allPlusButtons = driver.findElements(
	                By.xpath("//XCUIElementTypeLink[contains(@name,'+')]"));

	        // Filter those whose x < half screen
	        List<WebElement> leftSideButtons = allPlusButtons.stream()
	                .filter(el -> el.getRect().getX() > halfScreen)
	                .collect(Collectors.toList());

	        return leftSideButtons;
	    }
	    
	    public void clickSaveAndNext() {
	    	utils.scrollDownToElementByText("Save and Next");
	    	utils.click(saveAndnextButton);
	    }
	    
	    public boolean isGradeApplied() {
	        try {
	            return saveAndnextButton.isEnabled();  // true if grading done
	        } catch (Exception e) {
	            return false;
	        }
	    }
	    
	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,' +')]")
	    private WebElement leftPlusSingleButtons;
	    
	    @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,'✔')]")
	    private WebElement leftSingleOkButtons;
	    

	    @FindBy(xpath = "//XCUIElementTypeOther[@name='Do you want to select Retest?']")
	    private WebElement popUpResetMsz;
	    

	    @FindBy(xpath = "//XCUIElementTypeButton[@name='YES']")
	    private WebElement resetYesBtn;
	    
	    
	    public void SelectSinglePlusIcon() {
	    	leftPlusSingleButtons.click();
	    		utils.clickOnSegment(driver, gradeResponse, 4);
	    		leftNegativeExpandButtons.click();
	    	
	    }
	    
	    public void SelectSingleOkIcon() {
	    	leftSingleOkButtons.click();
	    		utils.clickOnSegment(driver, gradeResponse, 1);
	    	
	    }
	    
	    public String getPopupMessageAndYes() {
	        String msg = popUpResetMsz.getText();
	        resetYesBtn.click();
	        return msg;
	    }

	    
}
