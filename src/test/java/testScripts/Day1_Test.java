package testScripts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectsRepo.Day1_EvaluationPhaseGrading_page;
import pageObjectsRepo.Day1_GradeButton_page;
import pageObjectsRepo.Day1_ManeuversGrading_page;
import pageObjectsRepo.Day1_OralEvaluation_page;
import pageObjectsRepo.Day1_OverallOutcome_page;
import pageObjectsRepo.Day1_TraineeReview_page;
import pageObjectsRepo.DiscardBtn_page;
import pageObjectsRepo.Day1_EvaluationPhaseGrading_page;
import pageObjectsRepo.Day2_Grading_Complete_page;
//import pageObjectsRepo.Maneuvers_Grading_page;
import pageObjectsRepo.Day1_OralEvaluation_page;
import pageObjectsRepo.Validation_FFS1_Home_page;
import utilis.AppiumUtils;
import pageObjectsRepo.Validation_Day1_Home_page;

public class Day1_Test extends BaseClass {
	
	@Test(priority =0,description ="Print all static texts on Home Page")
    public void printHomePageStaticTexts() {
        Validation_Day1_Home_page home = new Validation_Day1_Home_page(driver);

        logInfo("Collecting all static texts from Home Page...");

        System.out.println("Page Title: " + getText(home.gradingSystemTitle));
        System.out.println("Trainer Info: " + getText(home.trainerIdLabel));
        System.out.println("Section Label: " + getText(home.trainingScheduleLabel));

        
        System.out.println("Table Headers:");
        System.out.println("Sch. Date: " + getText(home.schDateHeader));
        System.out.println("Device: " + getText(home.deviceHeader));
        System.out.println("Curriculum: " + getText(home.curriculumHeader));
        System.out.println("Lesson: " + getText(home.lessonHeader));
        System.out.println("Trainees: " + getText(home.traineesHeader));

       
        System.out.println("Single Event Forms: " + getText(home.singleEventFormsButton));
        System.out.println("Logout: " + getText(home.logoutButton));

        logPass("All static texts printed successfully.");
    }

    
    private String getText(WebElement element) {
        try {
            String text = element.getText();
            if (text == null || text.trim().isEmpty()) {
                text = element.getAttribute("value");  
                if (text == null || text.trim().isEmpty()) {
                    text = element.getAttribute("label");
                }
            }
            return text;
        } catch (Exception e) {
            return "[Error fetching text]";
        }
    }

    
    @Test(priority = 1, description = "validate Oral Evaluation to expand all + icon and clickable")
	public void validateExpandAllPlusIconAndClickable_Test()throws InterruptedException {
       
    	Day1_GradeButton_page day1GradeBtn = new Day1_GradeButton_page(driver);
        logInfo("Start selection Day1 GradeButton Test");
        Thread.sleep(5000);
        day1GradeBtn.selectCiriculumWithlession("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
        Thread.sleep(5000);
        day1GradeBtn.clickconfirmGradeButton();
        logPass("Complete Selection of Day1 Grading Test");
        
        try {
	        
	        List<WebElement> oralEvaluationSections = driver.findElements(By.xpath("//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')]"));

	        if (!oralEvaluationSections.isEmpty() && oralEvaluationSections.get(0).isDisplayed()) {
	            System.out.println("Oral Evaluation is present. Performing operations...");

	            logInfo("Navigating to Oral Evaluation and testing EVAL_A_1 LHS to RHS sync.");
	            Day1_OralEvaluation_page oep = new Day1_OralEvaluation_page(driver);

	            Thread.sleep(5000);
	            oep.clickToLHS_oral();

	            Thread.sleep(2000);
	            oep.clickOnPlusIconOfLHSAndClickOnCWP();
	            
	            Thread.sleep(5000);
	            oep.clickToLHS_oral();

	            Thread.sleep(5000);
	            oep.clickToRHS_oral();

	            Thread.sleep(5000);
	            oep.clickOnPlusIconOfRHSAndClickOnCWP();

	            Thread.sleep(5000);
	            oep.clickToRHS_oral();

	            

	            System.out.println("Oral Evaluation completed.");

	        } else {
	            System.out.println("Oral Evaluation isn't present.");
	        }
	    } catch (Exception e) {
	        System.out.println("Error during Oral Evaluation: " + e.getMessage());
	        e.printStackTrace();
	        Assert.fail("Oral Evaluation test failed due to an exception.");
	    }
      Day1_OralEvaluation_page oral=new Day1_OralEvaluation_page(driver);

      oral.clickOnDiscardBtn();
      
	}

    
    @Test(priority = 2, description = "validate Oral Evaluation to expand all + icon and change Grade")
   	public void validateExpandAllPlusIconAndChangeGrade_Test()throws InterruptedException {
          
       	Day1_GradeButton_page day1GradeBtn = new Day1_GradeButton_page(driver);
           logInfo("Start selection Day1 GradeButton Test");
           Thread.sleep(5000);
           day1GradeBtn.selectCiriculumWithlession("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
           day1GradeBtn.clickconfirmGradeButton();
           logPass("Complete Selection of Day1 Grading Test");
           
           try {
   	        
   	        List<WebElement> oralEvaluationSections = driver.findElements(By.xpath("//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')]"));

   	        if (!oralEvaluationSections.isEmpty() && oralEvaluationSections.get(0).isDisplayed()) {
   	            System.out.println("Oral Evaluation is present. Performing operations...");

   	            logInfo("Navigating to Oral Evaluation and testing EVAL_A_1 LHS to RHS sync.");
   	            Day1_OralEvaluation_page oep = new Day1_OralEvaluation_page(driver);

   	            Thread.sleep(5000);
   	            oep.clickToLHS_oral();

   	            Thread.sleep(2000);
   	            oep.clickOnPlusIconOfLHSAndChangeGrade();
   	            
   	            Thread.sleep(5000);
   	            oep.clickToLHS_oral();

   	            Thread.sleep(5000);
   	            oep.clickToRHS_oral();

   	            Thread.sleep(5000);
   	            oep.clickOnPlusIconOfRHSAndChangeGrade();

   	            Thread.sleep(5000);
   	            oep.clickToRHS_oral();

   	            

   	            System.out.println("Oral Evaluation completed.");

   	        } else {
   	            System.out.println("Oral Evaluation isn't present.");
   	        }
   	    } catch (Exception e) {
   	        System.out.println("Error during Oral Evaluation: " + e.getMessage());
   	        e.printStackTrace();
   	        Assert.fail("Oral Evaluation test failed due to an exception.");
   	    }
         Day1_OralEvaluation_page oral=new Day1_OralEvaluation_page(driver);
         oral.clickOnDiscardBtn();
       
          
   	}

    	
    
	//***********pass**********
	@Test (priority = 3,description = "Validate that clicking the Save button without performing Oral Evaluation displays a message, and print the message.")   
	public void validatePopUpMszDisplayWithoutPerformAction_Test() throws Exception {
		 Day1_GradeButton_page day1GradeBtn = new Day1_GradeButton_page(driver);
	        logInfo("Start selection Day1 GradeButton Test");
	        Thread.sleep(5000);
	        day1GradeBtn.selectCiriculumWithlession("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
	        Thread.sleep(5000);
	        day1GradeBtn.clickconfirmGradeButton();
	        Thread.sleep(5000);
	        logPass("pass gradeBtn");
	      
	        Day1_OralEvaluation_page oral=new Day1_OralEvaluation_page(driver);
	        oral.scrollAndClickSaveAndNext();
	        String actualMsg = oral.getPopupMessageAndDismiss();
	        Assert.assertEquals(actualMsg, "You must grade for all the questions  in ORAL KNOWLEDGE EVALUATION");
	        System.out.println("[PASS] Popup validated: " + actualMsg);
	        
			oral.clickOnDiscardBtn();
	}
	
	
	//***************pass***********
	@Test (priority = 4,description = "validate Evaluation phase grading to expand all + icon and clickable")   
	public void validateAbleToPerformEvaluationPhaseGrading_Test() throws Exception {
		 Day1_GradeButton_page day1GradeBtn = new Day1_GradeButton_page(driver);
	        logInfo("Start selection Day1 GradeButton Test");
	        Thread.sleep(5000);
	        day1GradeBtn.selectCiriculumWithlession("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
	        Thread.sleep(5000);
	        day1GradeBtn.clickconfirmGradeButton();
	        Thread.sleep(5000);
	        logPass("pass gradeBtn");
	        logInfo("Navigating to Evaluation Phase Grading and testing EVAL_A_1 & EVAL_B_1");

	        Day1_EvaluationPhaseGrading_page epgp = new Day1_EvaluationPhaseGrading_page(driver);
	        AppiumUtils utils = new AppiumUtils(driver); 

	        // Conditionally execute for EVAL_A_1 if present
	        By evalA1 = By.xpath("(//XCUIElementTypeLink[contains(@name,'EVAL_A_1')])[1]");
	        if (utils.isElementDisplayed(evalA1, 5)) {
	            System.out.println("➡ EVAL_A_1 is visible. Performing grading...");
	            epgp.clickPF_LHS_EvalA1();
	            Thread.sleep(2000);
	            epgp.clickCM1_LHS_EvalA1();
	            Thread.sleep(2000);
	            epgp.click_̦PRO_LHS_EvalA1(4);
	            Thread.sleep(2000);
	            epgp.clickCOM_RHS_EvalA1(5);
	            Thread.sleep(2000);
	            epgp.clickCOM_5_Alert_RHS_EvalA1();
	            Thread.sleep(2000);
	            epgp.clickCOM_5_Alert_Done_RHS_EvalA1();
	            Thread.sleep(1000);
	        } else {
	            System.out.println("EVAL_A_1 not found, skipping section.");
	        }

	        // Conditionally execute for EVAL_B_1 if present
	        By evalB1 = By.xpath("(//XCUIElementTypeLink[contains(@name,'EVAL_B_1')])[1]");
	        if (utils.isElementDisplayed(evalB1, 5)) {
	            System.out.println("➡ EVAL_B_1 is visible. Performing grading...");
	            epgp.click_LHS_EvalB1();
	            Thread.sleep(2000);
	            epgp.clickPF_LHS_EvalB1();
	            Thread.sleep(2000);
	            epgp.clickCM1_LHS_EvalB1();
	            Thread.sleep(2000);
	            epgp.click_̦PRO_LHS_EvalB1(4);
	            Thread.sleep(2000);
	            epgp.clickCOM_RHS_EvalB1(5);
	            Thread.sleep(2000);
	            epgp.clickCOM_5_Alert_RHS_EvalB1();
	            Thread.sleep(2000);
	            epgp.clickCOM_5_Alert_Done_RHS_EvalB1();
	            Thread.sleep(1000);
	        } else {
	            System.out.println("EVAL_B_1 not found, skipping section.");
	        }

	        // Click LHS and RHS to complete grading
	        System.out.println("Completing mandatory LHS/RHS grading...");
	        epgp.clickLHS_Evaluation_phase_grading();
	        epgp.clickRHS_Evaluation_phase_grading();
	        epgp.clickOnDiscardBtn();
	        System.out.println("Evaluation Phase Grading Completed Successfully.");
	   
	}
	    
	
	@Test (priority = 5,description = "validate manuevers valoidation grading and able to select Grade")   
	public void validateAbleToPerformManueversGrading_Test() throws Exception {
		 Day1_GradeButton_page day1GradeBtn = new Day1_GradeButton_page(driver);
	        logInfo("Start selection Day1 GradeButton Test");
	        Thread.sleep(5000);
	        day1GradeBtn.selectCiriculumWithlession("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
	        Thread.sleep(5000);
	        day1GradeBtn.clickconfirmGradeButton();
	        Thread.sleep(5000);
	        logPass("pass gradeBtn");
	        logInfo("Navigating to Evaluation Phase Grading and testing EVAL_A_1 & EVAL_B_1");

	        Day1_ManeuversGrading_page mgp = new Day1_ManeuversGrading_page(driver);
	        mgp.clickLHS_Evaluation_phase_grading();
	        Thread.sleep(5000);
	        mgp.clickRHS_Evaluation_phase_grading();
	        mgp.clickLHS_Maneuver();
	        Thread.sleep(5000);
	        mgp.clickRHS_Maneuver();
	        Thread.sleep(5000);
	        
	        mgp.clickLHS_EngineFailure();
	         Thread.sleep(5000);
	        mgp.clickToLHS_maneuver5();
	        Thread.sleep(5000);
	        mgp.clickPro_5_Alert_LHS_Maneuver();
	        Thread.sleep(5000);
	        mgp.clickPro_5_Alert_Done_LHS_Maneuver();
	        
	        Thread.sleep(5000);
	        mgp.clickRHS_EngineFaulure();
	        Thread.sleep(5000);
	        mgp.clickToRHS_maneuver5();
	        Thread.sleep(5000);
	        mgp.clickFpa_5_Alert_RHS_Maneuver();
	        Thread.sleep(5000);
	        mgp.clickFpa_5_Alert_Done_RHS_Maneuver();
	        
	        Thread.sleep(5000);
	        mgp.clickLHS_Maneuver();
	        Thread.sleep(5000);
	        mgp.clickRHS_Maneuver();
	        
	        
	        Thread.sleep(5000);
	        mgp.clickOnDiscardBtn();
	        Thread.sleep(5000);
	     
	}
	     
		
	
		
	
	
	@Test   (priority = 6,description = "End 2 End Day1 opertion perform with oral Evaluation")  
	public void day1GradingE2ETest() throws InterruptedException {
		
        Day1_GradeButton_page day1GradeBtn = new Day1_GradeButton_page(driver);
        logInfo("Start selection Day1 GradeButton Test");
        Thread.sleep(5000);
        day1GradeBtn.selectCiriculumWithlession("B777 OPC SEM A OCT 21-MAR 22 LP", "DAY 1 (SEM A OCT21-MAR22)");
        day1GradeBtn.clickconfirmGradeButton();
        
        logPass("Completed Day1 GtradeButton Grading Test");
     
     
     try {
         List<WebElement> oralSections = driver.findElements(By.xpath("//XCUIElementTypeLink[contains(@name,'ORAL KNOWLEDGE EVALUATION')]"));

         if (!oralSections.isEmpty()) {
             logInfo("Oral Evaluation section found. Performing grading...");

             logInfo("Navigating to Oral Evaluation and testing EVAL_A_1 LHS to RHS sync.");
	            Day1_OralEvaluation_page oep = new Day1_OralEvaluation_page(driver);

	            Thread.sleep(5000);
	            oep.clickToLHS_oral();

	            Thread.sleep(2000);
	            oep.clickOnPlusIconOfLHSAndClickOnCWP();
	            
	            Thread.sleep(5000);
	            oep.clickToLHS_oral();

	            Thread.sleep(5000);
	            oep.clickToRHS_oral();

	            Thread.sleep(5000);
	            oep.clickOnPlusIconOfRHSAndClickOnCWP();

	            Thread.sleep(5000);
	            oep.clickToRHS_oral();

	            
             logPass("Completed Oral Evaluation LHS & RHS grading.");
         } else {
             logInfo("Oral Evaluation section not present. Skipping.");
         }

     } catch (Exception e) {
         logFail("Error during Oral Evaluation: " + e.getMessage());
         AssertJUnit.fail("Oral Evaluation test failed.");
     }
     
     
     Day1_EvaluationPhaseGrading_page epgp = new Day1_EvaluationPhaseGrading_page(driver);
     AppiumUtils utils = new AppiumUtils(driver); 

     // Conditionally execute for EVAL_A_1 if present
     By evalA1 = By.xpath("(//XCUIElementTypeLink[contains(@name,'EVAL_A_1')])[1]");
     if (utils.isElementDisplayed(evalA1, 5)) {
         System.out.println("➡ EVAL_A_1 is visible. Performing grading...");
         epgp.clickPF_LHS_EvalA1();
         Thread.sleep(2000);
         epgp.clickCM1_LHS_EvalA1();
         Thread.sleep(2000);
         epgp.click_̦PRO_LHS_EvalA1(4);
         Thread.sleep(2000);
         epgp.clickCOM_RHS_EvalA1(5);
         Thread.sleep(2000);
         epgp.clickCOM_5_Alert_RHS_EvalA1();
         Thread.sleep(2000);
         epgp.clickCOM_5_Alert_Done_RHS_EvalA1();
         Thread.sleep(1000);
     } else {
         System.out.println("EVAL_A_1 not found, skipping section.");
     }

     // Conditionally execute for EVAL_B_1 if present
     By evalB1 = By.xpath("(//XCUIElementTypeLink[contains(@name,'EVAL_B_1')])[1]");
     if (utils.isElementDisplayed(evalB1, 5)) {
         System.out.println("➡ EVAL_B_1 is visible. Performing grading...");
         epgp.click_LHS_EvalB1();
         Thread.sleep(2000);
         epgp.clickPF_LHS_EvalB1();
         Thread.sleep(2000);
         epgp.clickCM1_LHS_EvalB1();
         Thread.sleep(2000);
         epgp.click_̦PRO_LHS_EvalB1(4);
         Thread.sleep(2000);
         epgp.clickCOM_RHS_EvalB1(5);
         Thread.sleep(2000);
         epgp.clickCOM_5_Alert_RHS_EvalB1();
         Thread.sleep(2000);
         epgp.clickCOM_5_Alert_Done_RHS_EvalB1();
         Thread.sleep(1000);
     } else {
         System.out.println("EVAL_B_1 not found, skipping section.");
     }

     // Click LHS and RHS to complete grading
     System.out.println("Completing mandatory LHS/RHS grading...");
     epgp.clickLHS_Evaluation_phase_grading();
     epgp.clickRHS_Evaluation_phase_grading();
   
     System.out.println("Evaluation Phase Grading Completed Successfully.");

     
    
    Day1_ManeuversGrading_page day1Maneuvers = new Day1_ManeuversGrading_page(driver);
    logInfo("Start Maneuvers grading  Test");
    day1Maneuvers.completeManeuverGrading();
    logPass("Completed Maneuvers grading LHS & RHS grading.");
    

    Day1_OverallOutcome_page overallOutcome = new Day1_OverallOutcome_page(driver);
    logInfo("Starting Grade for Overall outcome");
    overallOutcome.gradeAllLHS();
    overallOutcome.gradeAllRHS();
    overallOutcome.clickSaveAndNext();
    logPass("SucessFully perform Overall outcome");
    

    Day1_TraineeReview_page tr = new Day1_TraineeReview_page(driver);
    logInfo("Starting Day1 Trainee Rewiew Test");
    tr.scrollAndTraineeAcknowledgement();
    tr.clickSubmit();
    tr.clickOnOkButton();
    tr.clickSubmit();
    logPass("Day1 Trainee Review Test completed successfully");
    

    Day2_Grading_Complete_page gc = new Day2_Grading_Complete_page(driver);
    logInfo("Starting Day1 Grading completed Test");
    gc.clickAcknowledgement_Completed_ok();
    gc.clickComplete_Grading();
    logPass("Day1 Grading completed successfully");
    
    
	}

	

}
