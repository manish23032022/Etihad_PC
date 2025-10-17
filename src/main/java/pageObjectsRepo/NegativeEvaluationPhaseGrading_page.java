package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class NegativeEvaluationPhaseGrading_page {

	private AppiumDriver driver;
    AppiumUtils utils;
    
    

    public NegativeEvaluationPhaseGrading_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'EVALUATION PHASE GRADING')])[1]")
    private WebElement LHS_Evaluation_phase_grading;
    
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'EVALUATION PHASE GRADING')])[2]")
    private WebElement RHS_Evaluation_phase_grading;
    
    
    @FindBy(xpath = "//XCUIElementTypeOther[@name='PF PF']")
    private WebElement pf_LHS_EvalA1;

    @FindBy(xpath = "//XCUIElementTypeOther[@name='CM1 CM1']")
    private WebElement CM1_LHS_EvalA1;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'PRO')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
     private WebElement PRO_LHS_EvalA1;
    
    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value='0'])[1]")
    private WebElement Pro_1_Alert_LHS_EvalA1;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='DONE']")
    private WebElement Pro_1_Alert_Done_LHS_EvalA1;
   
    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'COM')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
    private WebElement COM_RHS_EvalA1;
    
    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value='0'])[2]")
    private WebElement COM_1_Alert_RHS_EvalA1;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='DONE']")
    private WebElement COM_1_Alert_Done_RHS_EvalA1;
    
    
    @FindBy(xpath = "(//XCUIElementTypeLink[contains(@name,'EVAL_B_1')])[1]")
    private WebElement LHS_EvalB1;
    
    @FindBy(xpath = "(//XCUIElementTypeOther[@name=\"PF\"])[1]")
    private WebElement pf_LHS_EvalB1;
    

    @FindBy(xpath = "(//XCUIElementTypeOther[@name=\"CM1\"])[1]")
    private WebElement CM1_LHS_EvalB1;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'PRO')])[1]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
    private WebElement PRO_LHS_EvalB1;
    
    @FindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'COM')])[2]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeOther")
    private WebElement COM_RHS_EvalB1;
    

    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value=\"0\"])[1]")
    private WebElement Pro_1_Alert_LHS_EvalB1;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"DONE\"]")
    private WebElement Pro_1_Alert_Done_LHS_EvalB1;
    
    
    @FindBy(xpath = "(//XCUIElementTypeSwitch[@value=\"0\"])[2]")
    private WebElement COM_1_Alert_RHS_EvalB1;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"DONE\"]")
    private WebElement COM_1_Alert_Done_RHS_EvalB1;
    
   
  
    
    
    
    public void clickPF_LHS_EvalA1() {
    	//pf_LHS_EvalA1.click();
    	utils.click(pf_LHS_EvalA1);
    }


     public void clickCM1_LHS_EvalA1() {
    	utils.click(CM1_LHS_EvalA1);
    }
    

     
     public void click_̦PRO_LHS_EvalA1(int option) {
	        utils.clickOnSegment(driver, PRO_LHS_EvalA1, option);
	    }
     
     public void clickPro_1_Alert_LHS_EvalA1() {
	        utils.tapOnElementUsingCenterCordinate(Pro_1_Alert_LHS_EvalA1);
	    }
  

  public void clickPro_1_Alert_Done_LHS_EvalA1(){
	        utils.tapOnElementUsingCenterCordinate(Pro_1_Alert_Done_LHS_EvalA1);
	    }


     
     public void clickCOM_RHS_EvalA1(int option) {
	        utils.clickOnSegment(driver, COM_RHS_EvalA1, option);
	    }





     public void clickCOM_1_Alert_RHS_EvalA1() {
	        utils.tapOnElementUsingCenterCordinate(COM_1_Alert_RHS_EvalA1);
	    }
     

     public void clickCOM_1_Alert_Done_RHS_EvalA1(){
	        utils.tapOnElementUsingCenterCordinate(COM_1_Alert_Done_RHS_EvalA1);
	    }
     
     //================================>>>>>>>>>>>>>>>>>
     
     public void click_LHS_EvalB1() {
      	//pf_LHS_EvalA1.click();
      	utils.click(LHS_EvalB1);
      }
     
     
     public void clickPF_LHS_EvalB1() {
     	//pf_LHS_EvalA1.click();
     	utils.click(pf_LHS_EvalB1);
     }


      public void clickCM1_LHS_EvalB1() {
     	utils.click(CM1_LHS_EvalB1);
     }
      
      //===EM2
      public void click_̦PRO_LHS_EvalB1(int option) {
	        utils.clickOnSegment(driver, PRO_LHS_EvalB1, option);
	    }

      
      public void clickPro_1_Alert_LHS_EvalB1() {
	        utils.tapOnElementUsingCenterCordinate(Pro_1_Alert_LHS_EvalB1);
	    }
 

 public void clickPro_1_Alert_Done_LHS_EvalB1(){
	        utils.tapOnElementUsingCenterCordinate(Pro_1_Alert_Done_LHS_EvalB1);
	    }

   
   public void clickCOM_RHS_EvalB1(int option) {
	        utils.clickOnSegment(driver, COM_RHS_EvalB1, option);
	    }


   public void clickCOM_1_Alert_RHS_EvalB1() {
	        utils.tapOnElementUsingCenterCordinate(COM_1_Alert_RHS_EvalB1);
	    }
   

   public void clickCOM_1_Alert_Done_RHS_EvalB1(){
	        utils.tapOnElementUsingCenterCordinate(COM_1_Alert_Done_RHS_EvalB1);
	    }
   
   
   
   public void clickLHS_Evaluation_phase_grading() {
	   LHS_Evaluation_phase_grading.click();
    }
   
   public void clickRHS_Evaluation_phase_grading() {
	   RHS_Evaluation_phase_grading.click();
    }
     
}
