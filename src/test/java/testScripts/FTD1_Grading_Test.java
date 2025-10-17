package testScripts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectsRepo.DiscardBtn_page;
import pageObjectsRepo.FFS1_GradeButton_page;
import pageObjectsRepo.FFS1_Grading_page;
import pageObjectsRepo.FFS1_OverallOutcome_page;
import pageObjectsRepo.FFS1_TraineeReview_page;
import pageObjectsRepo.FTD1_GradeButton_page;
import pageObjectsRepo.FTD1_Grading_page;
import pageObjectsRepo.FTD1_OverallOutcome_page;
import pageObjectsRepo.FTD1_TraineeReview_page;
import pageObjectsRepo.Day2_Grading_Complete_page;
import pageObjectsRepo.Validation_Annual_Line_Home_page;
import pageObjectsRepo.Validation_FTD1_Home_page;

public class FTD1_Grading_Test extends BaseClass{
	
	@Test(priority =0,description ="Print all static texts on Home Page",groups = "abc")
    public void printHomePageStaticTexts() {
        Validation_FTD1_Home_page home = new Validation_FTD1_Home_page(driver);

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
        
        FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
        logInfo("Start FTD1 Grading Test");
        ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
        ftdGradeBtn.clickconfirmGradeButton();
        logPass("Completed FTD1 Grading Test");
        
        FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
        logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
        Thread.sleep(5000);
        gradingPage.expandAndApplyLeftSide4();
        Assert.assertTrue(gradingPage.isGradeApplied(),"Grades were not applied successfully after expansion.");
        logPass("All LHS expand icons clicked and grading applied successfully.");
        
        DiscardBtn_page disBtn = new DiscardBtn_page(driver);
        disBtn.clickOnDiscardBtn(true);
        Thread.sleep(5000);
    }
    
    @Test(priority = 2, description = "Validate that the grade can be changed, a reset message is displayed, and print the reset message")
	public void validateChangeGrade_Test()throws InterruptedException {
       
    	  FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
          logInfo("Start FTD1 Grading Test");
          ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
          ftdGradeBtn.clickconfirmGradeButton();
          logPass("Completed FTD1 Grading Test");
          
        FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
        logInfo("Expanding each section and applying PER NOT MET and Incomplete...");
        gradingPage.SelectSinglePlusIcon();
        gradingPage.SelectSingleOkIcon();
        String actualMsg = gradingPage.getPopupMessageAndYes();
        AssertJUnit.assertEquals(actualMsg, "Do you want to select Retest?");
        System.out.println("[PASS] Popup validated: " + actualMsg);
        

        
	    DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		disBtn.clickOnDiscardBtn(true);
		Thread.sleep(5000);
    }
    
    @Test (priority = 3, description = "Validate Overall Assessment popup appears when saving and proceeding without completing Overall Competency grading")
	   
	public void validatePopUpOverallAssesement_Test() throws InterruptedException {
    	 FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
         logInfo("Start FTD1 Grading Test");
         ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
         ftdGradeBtn.clickconfirmGradeButton();
         logPass("Completed FTD1 Grading Test");
         
         FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
         logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
        // gradingPage.completeFullGrading();
         gradingPage.clickSaveAndNext();
         logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
        
         FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
         overallOutcome.clickSaveAndNext();

         String actualMsg = overallOutcome.getPopupMessageAndDismiss();
         AssertJUnit.assertEquals(actualMsg, "You must select 'OVERALL ASSESSMENT'");
         System.out.println("[PASS] Popup validated: " + actualMsg);
        
         DiscardBtn_page disBtn=new DiscardBtn_page(driver);
         disBtn.clickOnDiscardBtn(true);
         Thread.sleep(5000);
    }
    
   
    @Test (priority = 4, description = "To validate overall Competency under overall outcome")
	   
	public void validateOverall_Grade_Test() throws InterruptedException {
    	  FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
          logInfo("Start FTD1 Grading Test");
          ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
          ftdGradeBtn.clickconfirmGradeButton();
          logPass("Completed FTD1 Grading Test");
          
          FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
          logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
          gradingPage.completeFullGrading();
          gradingPage.clickSaveAndNext();
          logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
         
          FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
          logInfo("Starting Grade for Overall outcome");
          overallOutcome.gradeAllLHS();
          logPass("SucessFully perform Overall outcome");
        
        DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		disBtn.clickOnDiscardBtn(true);
		Thread.sleep(5000);
        
        
	}
        
    @Test (priority = 5, description = "To validate change grade overall Competency under overall outcome")
	   
	public void validateChangeOverall_Grade_Test() throws InterruptedException {
    	 FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
         logInfo("Start FTD1 Grading Test");
         ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
         ftdGradeBtn.clickconfirmGradeButton();
         logPass("Completed FTD1 Grading Test");
         
         FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
         logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
         gradingPage.completeFullGrading();
         gradingPage.clickSaveAndNext();
         logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
        
         FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
         logInfo("Starting Grade for Overall outcome");
         overallOutcome.gradeAllLHS();
         overallOutcome.changeAllGrade();
         logPass("SucessFully perform Overall outcome");
       
         DiscardBtn_page disBtn=new DiscardBtn_page(driver);
         disBtn.clickOnDiscardBtn(true);
         Thread.sleep(5000);
       
        
	}
    
    @Test (priority = 6, description = "To validate competency button is disable when select less than 2 grade overall Competency under overall outcome")
	   
	public void validateCompentencyBtnDisable_Test() throws InterruptedException {
    	 FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
         logInfo("Start FTD1 Grading Test");
         ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
         ftdGradeBtn.clickconfirmGradeButton();
         logPass("Completed FTD1 Grading Test");
         
         FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
         logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
         gradingPage.completeFullGrading();
         gradingPage.clickSaveAndNext();
         logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
        
         FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
         logInfo("Starting Grade for Overall outcome");
         overallOutcome.gradeAllLHS();
         overallOutcome.competencyBtnDisable();
         System.out.println("competency btn is disable");
         logPass("SucessFully perform Overall outcome");
        
        DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		disBtn.clickOnDiscardBtn(true);
		Thread.sleep(5000);
	}
	
    @Test (priority = 7, description = "To Validate adding a comment in the Comment box")
	   
	public void validateCommentBox_Test() throws InterruptedException {
    	 FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
         logInfo("Start FTD1 Grading Test");
         ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
         ftdGradeBtn.clickconfirmGradeButton();
         logPass("Completed FTD1 Grading Test");
         
         FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
         logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
         gradingPage.completeFullGrading();
         gradingPage.clickSaveAndNext();
         logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
        
         FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
         logInfo("Starting Grade for Overall outcome");
         overallOutcome.gradeAllLHS();
         overallOutcome.gradeAllRHS();
         overallOutcome.enterAdditionalComment("manish is sending sucessfull msz 😃 😀 😍 🤔");
         System.out.println("Comment box msz pass");
        
        DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		disBtn.clickOnDiscardBtn(true);
		Thread.sleep(5000);;
        
	}
    
    @Test (priority = 8, description = "Validate that the Trainee Acknowledgement button is visible and clickable, and print the popup message")
	   
	public void validateTraineeAcknowledgementBtn_Test() throws InterruptedException {
    	 FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
         logInfo("Start FTD1 Grading Test");
         ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
         ftdGradeBtn.clickconfirmGradeButton();
         logPass("Completed FTD1 Grading Test");
         
         FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
         logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
       // gradingPage.completeFullGrading();
         gradingPage.clickSaveAndNext();
         logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
        
         FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
         logInfo("Starting Grade for Overall outcome");
         overallOutcome.gradeAllLHS();
         overallOutcome.gradeAllRHS();
         overallOutcome.clickSaveAndNext();
         logPass("SucessFully perform Overall outcome");
        
        FTD1_TraineeReview_page tr = new FTD1_TraineeReview_page(driver);
        logInfo("Clicking Trainee Acknowledgement and validating popup...");
	    String popupMsg = tr.validateTraineeAcknowledgementPopup();
	    Assert.assertTrue(popupMsg.contains("checking event"), 
	        "Popup message validation failed! Found: " + popupMsg);
	    System.out.println("Successfully clicked on Trainee Acknowledgement Btn");

	    
	    tr.clickOnOverallOutcomeModule();
	    DiscardBtn_page disBtn = new DiscardBtn_page(driver);
	    disBtn.clickOnDiscardBtn(true);
	
	}
	
	

    @Test (priority = 9, description = "To Perform FTD1 End 2 End operation in positive grade flow")
      
	public void lTD1GradeE2ETest() throws InterruptedException {
        FTD1_GradeButton_page ftdGradeBtn = new FTD1_GradeButton_page(driver);
        logInfo("Start FTD1 Grading Test");
        ftdGradeBtn.selectCiriculumWithlession("A320 COMMAND UPGRADE COURSE", "FTD 1 A320 CUC");
        ftdGradeBtn.clickconfirmGradeButton();
        logPass("Completed FTD1 Grading Test");
        
        FTD1_Grading_page gradingPage = new FTD1_Grading_page(driver);
        logInfo("Expanding each section and applying Grade PRO,FPA,FPM...");
        gradingPage.completeFullGrading();
        gradingPage.clickSaveAndNext();
        logPass("Successfully graded all sections with applying Grade PRO,FPA,FPM");
       
        FTD1_OverallOutcome_page overallOutcome = new FTD1_OverallOutcome_page(driver);
        logInfo("Starting Grade for Overall outcome");
        overallOutcome.gradeAllLHS();
        overallOutcome.gradeAllRHS();
        overallOutcome.clickSaveAndNext();
        logPass("SucessFully perform Overall outcome");
        
        FTD1_TraineeReview_page tr = new FTD1_TraineeReview_page(driver);
        logInfo("Starting FTD1 Trainee Rewiew Test");
        tr.scrollAndTraineeAcknowledgement();
        tr.clickSubmit();
        tr.clickOnOkButton();
        tr.clickSubmit();
        logPass("FTD1 Trainee Review Test completed successfully");
    
        Day2_Grading_Complete_page gc = new Day2_Grading_Complete_page(driver);
        logInfo("Starting FTD1 Grading completed Test");
        gc.clickAcknowledgement_Completed_ok();
        gc.clickComplete_Grading();
        logPass("FTD1 Grading completed successfully");
   
	}

}
