package testScripts;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectsRepo.Day2_Grading_SBT_page;

public class Scenario_based_Training_day2_Test extends BaseClass {
	
	@Test(priority = 0, description = "Use Day2 test functionality in another test")
    public void useDay1TestInAnotherTest() throws InterruptedException {
        Day2_Test day2Test = new Day2_Test();
        day2Test.driver = this.driver; // Share the driver if needed
        day2Test.clickOnDay1GradeButton();
        System.out.println("Day2 Page open");
    }
	
	@Test(dependsOnMethods = { "useDay1TestInAnotherTest" },priority=1,description = "Test case 1 from manual test cases")
    public void testScenarioBasedTraining() throws InterruptedException {
        logInfo("Navigating to Evaluation Phase Grading and testing SBT LHS to RHS sync.");
       
      Day2_Grading_SBT_page sbtd2=new Day2_Grading_SBT_page(driver);
      
//      epgp.clickPF_LHS_EvalA1();
      
     sbtd2.clickToLHS_SBT();
     Thread.sleep(10000);
     sbtd2.clickPF_LHS_SBT();
     Thread.sleep(10000);
     sbtd2.clickCM1_LHS_SBT();
     Thread.sleep(10000);
     sbtd2.click_̦PRO_LHS_SBT(4);
     sbtd2.clickCOM_RHS_SBT(5);
     Thread.sleep(10000);
     sbtd2.clickCOM_5_Alert_RHS_SBT();
     sbtd2.clickCOM_5_Alert_Done_RHS_SBT();
     Thread.sleep(10000);
     sbtd2.clickSaveAndNext();
      
 
	}

}
