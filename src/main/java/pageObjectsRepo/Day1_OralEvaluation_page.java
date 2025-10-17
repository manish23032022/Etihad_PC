package pageObjectsRepo;
 
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;
 
public class Day1_OralEvaluation_page {
	private AppiumDriver driver;
    AppiumUtils utils;

 
    public Day1_OralEvaluation_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,\"ORAL KNOWLEDGE EVALUATION\")])[1]")
    private WebElement LHS_oral;
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,\"ORAL KNOWLEDGE EVALUATION\")])[2]")
    private WebElement RHS_oral;
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]")
    private List<WebElement> AllPlusIconLHS;
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]")
    private List<WebElement> AllPlusIconRHS;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Response']/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther")
    private WebElement LHS_oral_grader_Response;
    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Response']/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther")
    private WebElement RHS_oral_grader_Response;

    public void clickToLHS_oral() {
    	utils.scrollDown(750);
    	utils.scrollDown(750);
	    utils.click(LHS_oral);
	}
 
     
    public void clickToRHS_oral() {
    	utils.scrollDown(750);
    	utils.scrollDown(750);
  	    utils.click(RHS_oral);
  	}
    /**
    (//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]
    **/
    
    int elemnum=0;
    public void clickOnPlusIconOfLHSAndClickOnCWP() throws InterruptedException {
   	   // utils.scrollToElementByText("MANEUVERS VALIDATION GRADING +");
    	System.out.println("all plus icon size: "+AllPlusIconLHS.size());
    	for(WebElement elemnt:AllPlusIconLHS) {
    		System.out.println("this is the text : "+elemnt.getAttribute("name"));
    		if(elemnt.getAttribute("name").contains("MANEUVERS VALIDATION GRADING") || elemnt.getAttribute("name").contains("ORAL KNOWLEDGE EVALUATION")) {
    			
    			break;
    		}
    	
			driver.findElement(By.xpath(("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]"))).click();

			utils.scrollUp(450);
			System.out.println(elemnum);
			elemnum++;
			clickToLHS_oral_cwp();
			driver.findElement(By.xpath("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'-')]")).click();
		}
   	}
    public void clickOnPlusIconOfRHSAndClickOnCWP() throws InterruptedException {
    	   // utils.scrollToElementByText("MANEUVERS VALIDATION GRADING +");
    	System.out.println("all plus icon size: "+AllPlusIconRHS.size());
     	for(WebElement elemnt:AllPlusIconRHS) {
     		System.out.println("this is the text : "+elemnt.getAttribute("name"));
     		if(elemnt.getAttribute("name").contains("MANEUVERS VALIDATION GRADING") || elemnt.getAttribute("name").contains("ORAL KNOWLEDGE EVALUATION")) {
    			break;
    		}
			driver.findElement(By.xpath(("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]"))).click();	
				
				utils.scrollUp(450);
				System.out.println(elemnum);
				elemnum++;
				clickToRHS_oral_cwp();
			
			driver.findElement(By.xpath("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'-')]")).click();
			
     	
     	}
    	}

    public void clickToLHS_oral_cwp() {
   	    utils.clickOnSegment(driver,LHS_oral_grader_Response,2);
   	}
    public void clickToRHS_oral_cwp() {
    	    utils.clickOnSegment(driver,RHS_oral_grader_Response,2);
    	}
    
    public void clickToLHS_oralAndChangeGrade() {
   	    utils.clickOnSegment(driver,LHS_oral_grader_Response,2);

   	    utils.clickOnSegment(driver,LHS_oral_grader_Response,0);
   	}
    public void clickToRHS_oralAndChangeGrade() {
    	    utils.clickOnSegment(driver,RHS_oral_grader_Response,2);

    	    utils.clickOnSegment(driver,RHS_oral_grader_Response,0);
    	}


    public  void clickOnSegment(AppiumDriver driver, WebElement element, int indexToClick) {
        if (indexToClick < 0 || indexToClick > 3) {
            throw new IllegalArgumentException("Index must be between 0 and 3");
        }
 
        // Get element location and size
        int startX = element.getLocation().getX();
        int startY = element.getLocation().getY();
        int elementWidth = element.getSize().getWidth();
        int elementHeight = element.getSize().getHeight();
 
        // Calculate width of each segment
        int segmentWidth = elementWidth / 4;
 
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
    
    public void clickOnPlusIconOfLHSAndChangeGrade() throws InterruptedException {
    	   // utils.scrollToElementByText("MANEUVERS VALIDATION GRADING +");
     	System.out.println("all plus icon size: "+AllPlusIconLHS.size());
     	for(WebElement elemnt:AllPlusIconLHS) {
     		System.out.println("this is the text : "+elemnt.getAttribute("name"));
     		if(elemnt.getAttribute("name").contains("MANEUVERS VALIDATION GRADING") || elemnt.getAttribute("name").contains("ORAL KNOWLEDGE EVALUATION")) {
     			
     			break;
     		}
     	
 			driver.findElement(By.xpath(("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]"))).click();

 			utils.scrollUp(450);
 			System.out.println(elemnum);
 			elemnum++;
 			clickToLHS_oralAndChangeGrade();
 			driver.findElement(By.xpath("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'-')]")).click();
 		}
    	}
     public void clickOnPlusIconOfRHSAndChangeGrade() throws InterruptedException {
     	   // utils.scrollToElementByText("MANEUVERS VALIDATION GRADING +");
     	System.out.println("all plus icon size: "+AllPlusIconRHS.size());
      	for(WebElement elemnt:AllPlusIconRHS) {
      		System.out.println("this is the text : "+elemnt.getAttribute("name"));
      		if(elemnt.getAttribute("name").contains("MANEUVERS VALIDATION GRADING") || elemnt.getAttribute("name").contains("ORAL KNOWLEDGE EVALUATION")) {
     			break;
     		}
 			driver.findElement(By.xpath(("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'+')]"))).click();	
 				
 				utils.scrollUp(450);
 				System.out.println(elemnum);
 				elemnum++;
 				clickToRHS_oralAndChangeGrade();
 				driver.findElement(By.xpath("(//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeLink[contains(@name,'-')]")).click();
 		}
     	}
     

     @FindBy(xpath = "//XCUIElementTypeButton[@name='Save and Next']")
     private WebElement SaveAndNext;
     
     public void scrollAndClickSaveAndNext() {
		   utils.scrollToText("Save and Next");
		   utils.click(SaveAndNext);
	    }
     

     @FindBy(xpath = "//XCUIElementTypeStaticText[@name='You must grade for all the questions  in ORAL KNOWLEDGE EVALUATION']")
     private WebElement popUpOralEval;
     

     @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
     private WebElement okAlertPopup;
     
     public String getPopupMessageAndDismiss() {
         String msg = popUpOralEval.getText();
         okAlertPopup.click();
         return msg;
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
     
}   



