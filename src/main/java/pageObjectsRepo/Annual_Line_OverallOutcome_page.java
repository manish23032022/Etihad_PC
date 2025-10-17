package pageObjectsRepo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Annual_Line_OverallOutcome_page {
	
	 private AppiumDriver driver;
	    AppiumUtils utils;

	    // Constructor
	    public Annual_Line_OverallOutcome_page(AppiumDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils = new AppiumUtils(driver);
	    }
	    
	    @FindBy(xpath = "//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[5]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
	     private List<WebElement> AllGrade;

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'PRO')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	     private WebElement PRO_AllGrade;
	    
	    
	    @FindBy(xpath ="//XCUIElementTypeStaticText[contains(@name,'OB')]")
	    private WebElement oB_Alert;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name='DONE']")
	    private WebElement obAlertDoneBtn;

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'COM')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement COM_AllGrade;
	    
	    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value=\"0\"])[4]")
	    private WebElement COM_5_Alert;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"DONE\"]")
	    private WebElement COM_5_Alert_Done;
	    

	    @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
	    public WebElement okBtn;
	    
	    @FindBy(xpath ="//XCUIElementTypeStaticText[@name='You have assigned a Competency Grade of 1. The Overall Outcome 'Additional Training Required' has been assigned']")
	    public WebElement popUpMzsChangeGrade_4_To_1_Btn;
	    

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'FPA')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement FPA_AllGrade;
	    
	    

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'FPM')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement FPM_AllGrade;
	    

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'KNO')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement KNO_AllGrade;
	    

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'LTW')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement LTW_AllGrade;
	    

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'PSD')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement PSD_AllGrade;
	    

	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'SAW')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement SAW_AllGrade;
	    
	    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'WLM')])/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
	    private WebElement WLM_AllGrade;
	    

	    @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Competent')]")
	    private WebElement competent;
	    
	    @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Completed')]")
	    private WebElement completed;
	    
	    
	    @FindBy(xpath = "//XCUIElementTypeTextView")
	    private WebElement additionalComment;
	    
	    @FindBy(xpath = "//XCUIElementTypeButton[@name='Save and Next']")
	     private WebElement SaveAndNext;
	    
	    public void SelectAllGrade() {
	    	for(WebElement grade: AllGrade) {
	    		utils.clickOnSegment(driver, grade, 4);
	    	}
	    }
	    
	    public void selectAllGrade_1_with_OB() {
	    	for(WebElement grade: AllGrade) {
	    		utils.clickOnSegment(driver, grade, 1);
	    		utils.tapOnElementUsingCenterCordinate(oB_Alert);
	    		obAlertDoneBtn.click();
//	    		String msz = popUpMzsChangeGrade_4_To_1_Btn.getText();
//	    		System.out.println(msz);
	    		okBtn.click();
	    		//utils.tapOnElementUsingCenterCordinate(okBtn);
	    	}
	    }
	    
	    public void enterAdditionalComment(String message) {
	        try {
	            if (additionalComment.isDisplayed() && additionalComment.isEnabled()) {
	                additionalComment.clear(); 
	                additionalComment.sendKeys(message);
	                System.out.println("[INFO] Entered comment: " + message);
	            } else {
	                System.out.println("[WARN] Additional Comment box is not visible or not enabled.");
	            }
	        } catch (Exception e) {
	            System.out.println("[ERROR] Failed to enter comment: " + e.getMessage());
	        }
	    }

	    
	    public void click_̦PRO(int option) {
	        utils.clickOnSegment(driver, PRO_AllGrade, option);
	    }
	    

	     public void click_COM(int option) {
		        utils.clickOnSegment(driver, COM_AllGrade, option);
	     }
	    
	     public void clickCOM_5_Alert() {
	        utils.tapOnElementUsingCenterCordinate(COM_5_Alert);
	     }
     

	     public void clickCOM_5_Alert_Done(){
	        utils.tapOnElementUsingCenterCordinate(COM_5_Alert_Done);
	     }
	     
	     public void click_̦FPA(int option) {
		        utils.clickOnSegment(driver, FPA_AllGrade, option);
		    }
	     
	     public void click_̦FPM(int option) {
		        utils.clickOnSegment(driver, FPM_AllGrade, option);
		    }
	     
	     public void click_̦KNO(int option) {
		        utils.clickOnSegment(driver, KNO_AllGrade, option);
		    }
	     
	     public void click_̦LTW(int option) {
		        utils.clickOnSegment(driver, LTW_AllGrade, option);
		    }
	     
	     public void click_̦PSD(int option) {
		        utils.clickOnSegment(driver, PSD_AllGrade, option);
		    }
	     
	     public void click_̦SAW(int option) {
		        utils.clickOnSegment(driver, SAW_AllGrade, option);
		    }
	     
	     public void click_̦WLM(int option) {
		        utils.clickOnSegment(driver, WLM_AllGrade, option);
		    }
	     
	     public void clickCompetent() {
	    	    try {
	    	        if (competent.isDisplayed() && competent.isEnabled()) {
	    	            utils.click(competent);
	    	            System.out.println("[INFO] Competent button clicked successfully.");
	    	        } else {
	    	            System.out.println("[WARN] Competent button is disabled or not clickable.");
	    	        }
	    	    } catch (Exception e) {
	    	        System.out.println("[ERROR] Unable to click Competent button: " + e.getMessage());
	    	    }
	    	}
	     
	     public void clickTextCompetent() {
	    	    try {
	    	        String buttonText = competent.getText();

	    	        // fallback for iOS if getText() is empty
	    	        if (buttonText == null || buttonText.trim().isEmpty()) {
	    	            buttonText = competent.getAttribute("label");
	    	        }

	    	        if (buttonText != null && buttonText.contains("Competent")) {
	    	            System.out.println("[INFO] Button text found: " + buttonText);
	    	            competent.click();
	    	            System.out.println("[INFO] Competent button clicked successfully.");
	    	        } else {
	    	            System.out.println("[WARN] Expected text 'Competent' not found! Actual text: " + buttonText);
	    	        }

	    	    } catch (Exception e) {
	    	        System.out.println("[ERROR] Unable to click Competent button: " );
	    	    }
	    	}


	     
	     public void clickCompleted() {
		      	utils.click(completed);
		      }
	     
	     public void scrollAndClickSaveAndNext() {
			   utils.scrollDownToElementByText("Save and Next");
			   utils.click(SaveAndNext);
		    }
	     
}


