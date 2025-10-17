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

public class Day2_Grading_SBT_page {
	
	 private AppiumDriver driver;
	 AppiumUtils utils;
	 // Constructor to initialize the Appium driver and page factory
	     public Day2_Grading_SBT_page(AppiumDriver driver) {
	    	 	this.driver = driver;
		        PageFactory.initElements(driver, this);
		        utils=new AppiumUtils(driver);
		
	    }
	    
	     @FindBy(xpath = "//XCUIElementTypeLink[contains(@name,'SBT: 1')]")
	     private WebElement LHS_SBT;
	     
	     @FindBy(xpath = "(//XCUIElementTypeOther[@name=\"PF\"])[1]")
	     private WebElement pf_LHS_SBT;

	     @FindBy(xpath = "(//XCUIElementTypeOther[@name=\"CM1\"])[1]")
	     private WebElement CM1_LHS_SBT;
	     
//	     @FindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"4\"])[1]")
//	     private WebElement PRO_4_LHS_EvalA1;
	     
	     @FindBy(xpath = "//XCUIElementTypeOther[@name=\"EBT Form\"]/XCUIElementTypeOther[8]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
	     private WebElement PRO_LHS_SBT;
	     //===>//XCUIElementTypeOther[@name="EBT Form"]/XCUIElementTypeOther[9]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther
	     
	     @FindBy(xpath = "//XCUIElementTypeOther[@name=\"EBT Form\"]/XCUIElementTypeOther[12]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
	     private WebElement COM_RHS_SBT;
	     //===>//XCUIElementTypeOther[@name="EBT Form"]/XCUIElementTypeOther[15]/XCUIElementTypeOther[3]/XCUIElementTypeOther[2]/XCUIElementTypeOther
	   //XCUIElementTypeOther[@name="EBT Form"]/XCUIElementTypeOther[8]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther
	     
	     @FindBy(xpath = "(//XCUIElementTypeSwitch[@value=\"0\"])[2]")
	     private WebElement COM_5_Alert_RHS_SBT;
	     
	     @FindBy(xpath = "//XCUIElementTypeButton[@name=\"DONE\"]")
	     private WebElement COM_5_Alert_Done_RHS_SBT;
	     
	     @FindBy(xpath = "//XCUIElementTypeButton[@name=\"Save and Next\"]")
	     private WebElement SaveAndNext;
	     
//	   
	     public void clickToLHS_SBT() {
	  	    utils.click(LHS_SBT);
	  	}
	     
	     public void clickPF_LHS_SBT() {
	     	//pf_LHS_EvalA1.click();
	     	utils.click(pf_LHS_SBT);
	     }


	      public void clickCM1_LHS_SBT() {
	     	utils.click(CM1_LHS_SBT);
	     }
	     

	      
	      public void click_̦PRO_LHS_SBT(int option) {
	 	        utils.clickOnSegment(driver, PRO_LHS_SBT, option);
	 	    }


	      
	      public void clickCOM_RHS_SBT(int option) {
	 	        utils.clickOnSegment(driver, COM_RHS_SBT, option);
	 	    }





	      public void clickCOM_5_Alert_RHS_SBT() {
	 	        utils.tapOnElementUsingCenterCordinate(COM_5_Alert_RHS_SBT);
	 	    }
	      

	      public void clickCOM_5_Alert_Done_RHS_SBT(){
	 	        utils.tapOnElementUsingCenterCordinate(COM_5_Alert_Done_RHS_SBT);
	 	    }
	      
	      public void clickSaveAndNext() {
	        //  utils.scrollDownToElementByText("Save and Next");
		     	utils.click(SaveAndNext);
		     }
	      

	      @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[8]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
	      private List<WebElement> leftSideAllOverallGrades;
	      
	      @FindBy(xpath ="//XCUIElementTypeOther[@name='EBT Form']/XCUIElementTypeOther[12]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther")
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
	              utils.clickOnSegment(driver,grade, 0); 
	          }
	          
	      }

	      public void gradeChangeAllRHS() throws InterruptedException {
	          for (WebElement grade : rightSideAllOverallGrades) {
	             
	              utils.clickOnSegment(driver,grade, 4);
	              utils.clickOnSegment(driver,grade, 0);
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
	      
	    
}
