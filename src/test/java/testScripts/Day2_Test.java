package testScripts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectsRepo.Day2_GradeButton_page;
import pageObjectsRepo.Day2_Grading_Complete_page;
import pageObjectsRepo.Day2_Grading_SBT_page;
import pageObjectsRepo.Day2_Trainee_Review_page;
import pageObjectsRepo.DiscardBtn_page;
import pageObjectsRepo.Validation_Day2_Home_page;
import pageObjectsRepo.Day2_Overall_outcome_page;

public class Day2_Test extends BaseClass{
	
	@Test(priority =0,description ="Print all static texts on Home Page",groups = "abc")
    public void printHomePageStaticTexts() {
        Validation_Day2_Home_page home = new Validation_Day2_Home_page(driver);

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
    
    @Test(priority = 1, description = "Validate expand all + icons are clickable and able to select grade")
    public void validateExpandAllPlusIconAndClickable_Test() throws InterruptedException {
    	
    	 Day2_GradeButton_page gradeBtn = new Day2_GradeButton_page(driver);
	        logInfo("Start FTD1 Grading Test");
	        gradeBtn.selectCiriculumWithlession("A350 OPC SEM B APR22-SEP22", "DAY 2 (OPC SEM B APR22-SEP22)");
	        gradeBtn.clickconfirmGradeButton();
	        logPass("Completed FTD1 Grading Test");
	       Thread.sleep(5000);
     
			Day2_Grading_SBT_page scenario=new Day2_Grading_SBT_page(driver);
			logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
			scenario.clickToLHS_SBT();
			Thread.sleep(5000);
			scenario.clickPF_LHS_SBT();
			scenario.clickCM1_LHS_SBT();
			scenario.gradeAllLHS();
			scenario.gradeAllRHS();
			logPass("All LHS and RHS expand icons clicked and grading applied successfully.");
	
			DiscardBtn_page disBtn = new DiscardBtn_page(driver);
	        disBtn.clickOnDiscardBtn(true);
	        Thread.sleep(5000);
    }
    
    
    @Test(priority = 2, description = "Validate that the grade can be changed")
   	public void validateChangeGrade_Test()throws InterruptedException {
          

   	 Day2_GradeButton_page gradeBtn = new Day2_GradeButton_page(driver);
	        logInfo("Start Day2 Grading Test");
	        gradeBtn.selectCiriculumWithlession("A350 OPC SEM B APR22-SEP22", "DAY 2 (OPC SEM B APR22-SEP22)");
	        gradeBtn.clickconfirmGradeButton();
	        logPass("Completed Day2 Grading Test");
	       Thread.sleep(5000);
    
			Day2_Grading_SBT_page scenario=new Day2_Grading_SBT_page(driver);
			logInfo("To validate each section applying Grade PRO,FPA,FPM...and change with other grade");
			scenario.clickToLHS_SBT();
			Thread.sleep(5000);
			scenario.clickPF_LHS_SBT();
			scenario.clickCM1_LHS_SBT();
			scenario.gradeChangeAllLHS();
			scenario.gradeChangeAllRHS();
			logPass("All LHS and RHS Section grading applied successfully and cahnged grade also");
			
           
			DiscardBtn_page disBtn=new DiscardBtn_page(driver);
			disBtn.clickOnDiscardBtn(true);
			Thread.sleep(5000);
       }
       
			
    @Test (priority = 3, description = "Validate Overall Assessment popup appears when saving and proceeding without completing Overall Competency grading")
	   
   	public void validatePopUpOverallAssesement_Test() throws InterruptedException {
    	 Day2_GradeButton_page gradeBtn = new Day2_GradeButton_page(driver);
	        logInfo("Start FTD1 Grading Test");
	        gradeBtn.selectCiriculumWithlession("A350 OPC SEM B APR22-SEP22", "DAY 2 (OPC SEM B APR22-SEP22)");
	        gradeBtn.clickconfirmGradeButton();
	        logPass("Completed FTD1 Grading Test");
	        Thread.sleep(5000);
  
			Day2_Grading_SBT_page scenario=new Day2_Grading_SBT_page(driver);
			logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
			scenario.clickToLHS_SBT();
			Thread.sleep(5000);
			scenario.clickPF_LHS_SBT();
			scenario.clickCM1_LHS_SBT();
			scenario.gradeAllLHS();
			scenario.gradeAllRHS();
			scenario.clickSaveAndNext();
			logPass("All LHS and RHS expand icons clicked and grading applied successfully.");
	
 

	         Day2_Overall_outcome_page overallOutcome = new Day2_Overall_outcome_page(driver);
	         overallOutcome.clickSaveAndNextButton();
            String actualMsg = overallOutcome.getPopupMessageAndDismiss();
            AssertJUnit.assertEquals(actualMsg, "You must select 'OVERALL ASSESSMENT'");
            System.out.println("[PASS] Popup validated: " + actualMsg);
           
            DiscardBtn_page disBtn=new DiscardBtn_page(driver);
            disBtn.clickOnDiscardBtn(true);
            Thread.sleep(5000);
       }
    
    @Test (priority = 4, description = "To validate overall Competency under overall outcome")
	   
   	public void validateOverall_Grade_Test() throws InterruptedException {
       	  
    	 Day2_GradeButton_page gradeBtn = new Day2_GradeButton_page(driver);
	        logInfo("Start FTD1 Grading Test");
	        gradeBtn.selectCiriculumWithlession("A350 OPC SEM B APR22-SEP22", "DAY 2 (OPC SEM B APR22-SEP22)");
	        gradeBtn.clickconfirmGradeButton();
	        logPass("Completed FTD1 Grading Test");
	        Thread.sleep(5000);
  
			Day2_Grading_SBT_page scenario=new Day2_Grading_SBT_page(driver);
			logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
			scenario.clickToLHS_SBT();
			Thread.sleep(5000);
			scenario.clickPF_LHS_SBT();
			scenario.clickCM1_LHS_SBT();
			scenario.gradeAllLHS();
			scenario.gradeAllRHS();
			scenario.clickSaveAndNext();
			logPass("All LHS and RHS expand icons clicked and grading applied successfully.");
	
			 Day2_Overall_outcome_page outcome = new Day2_Overall_outcome_page(driver);
			 logInfo("To perform Overall Assesement Competency for Overall outcome");
			 outcome.gradeAllLHS();
			 outcome.gradeAllRHS();
		     outcome.clickLHS_Overall_Assessment_Compotent();
		     outcome.clickRHS_Overall_Assessment_Compotent();
		     logInfo("SucessFull perform Overall Assesement Competency for Overall outcome");
				 
    	
		     DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		     disBtn.clickOnDiscardBtn(true);
		     Thread.sleep(5000);
           
           
   	}
    
    @Test (priority = 5, description = "To validate change grade overall Competency under overall outcome")
	   
   	public void validateChangeOverall_Grade_Test() throws InterruptedException {
    	 Day2_GradeButton_page gradeBtn = new Day2_GradeButton_page(driver);
	        logInfo("Start FTD1 Grading Test");
	        gradeBtn.selectCiriculumWithlession("A350 OPC SEM B APR22-SEP22", "DAY 2 (OPC SEM B APR22-SEP22)");
	        gradeBtn.clickconfirmGradeButton();
	        logPass("Completed FTD1 Grading Test");
	        Thread.sleep(5000);

			Day2_Grading_SBT_page scenario=new Day2_Grading_SBT_page(driver);
			logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
			scenario.clickToLHS_SBT();
			Thread.sleep(5000);
			scenario.clickPF_LHS_SBT();
			scenario.clickCM1_LHS_SBT();
			scenario.gradeAllLHS();
			scenario.gradeAllRHS();
			scenario.clickSaveAndNext();
			logPass("All LHS and RHS expand icons clicked and grading applied successfully.");
	
			 Day2_Overall_outcome_page outcome = new Day2_Overall_outcome_page(driver);
			 logInfo("To perform Overall Assesement Competency for Overall outcome");
			 outcome.gradeChangeAllLHS();
			 outcome.gradeChangeAllRHS();
		    logPass("SucessFully perform Overall outcome");
          
            DiscardBtn_page disBtn=new DiscardBtn_page(driver);
            disBtn.clickOnDiscardBtn(true);
            Thread.sleep(5000);
          
           
   	}
    	
    
	
	@Test(priority =6,description = "Verify user can click on Grade button in gradeBtn page")
    public void clickOnDay1GradeButton() throws InterruptedException {
		 Day2_GradeButton_page gradeBtn = new Day2_GradeButton_page(driver);
	        logInfo("Start FTD1 Grading Test");
	        gradeBtn.selectCiriculumWithlession("A350 OPC SEM B APR22-SEP22", "DAY 2 (OPC SEM B APR22-SEP22)");
	        gradeBtn.clickconfirmGradeButton();
	        logPass("Completed FTD1 Grading Test");
	       Thread.sleep(5000);
        
			Day2_Grading_SBT_page scenario=new Day2_Grading_SBT_page(driver);
	      
			scenario.clickToLHS_SBT();
			Thread.sleep(5000);
			scenario.clickPF_LHS_SBT();
			Thread.sleep(5000);
			scenario.clickCM1_LHS_SBT();
			Thread.sleep(5000);
			scenario.gradeAllLHS();
			scenario.gradeAllRHS();
			scenario.clickSaveAndNext();
         
	        System.out.println("Scenario based training completed");
	        Day2_Overall_outcome_page outcome = new Day2_Overall_outcome_page(driver);
	       

			outcome.gradeAllLHS();
			outcome.gradeAllRHS();
	        outcome.clickLHS_Overall_Assessment_Compotent();
	        outcome.clickRHS_Overall_Assessment_Compotent();
	        outcome.clickSaveAndNextButton();
	       // outcome.clickConfirm_default_grade();
	        System.out.println("Overall Outcome completed");
	        
	        Day2_Trainee_Review_page traineeReview = new Day2_Trainee_Review_page(driver);
	        traineeReview.scrollAndClickTraineeAcknowledgement();
	        traineeReview.clickInstructorAcknowledgementSubmit();
	        traineeReview.clickTrainee1AcknowledgementOk();
	        traineeReview.clickInstructorAcknowledgementSubmit();
	        System.out.println("Trainee Review completed");
	       
	        Day2_Grading_Complete_page gradingComp = new Day2_Grading_Complete_page(driver);
	        gradingComp.clickAcknowledgement_Completed_ok();
	        gradingComp.clickComplete_Grading();
	        System.out.println("Grading Complete completed");
	    

        
    }

}
