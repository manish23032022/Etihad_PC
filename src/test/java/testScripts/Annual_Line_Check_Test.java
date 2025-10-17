package testScripts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjectsRepo.Annual_Line_GradeButton_page;
import pageObjectsRepo.Annual_Line_GradingDiscussion_page;
import pageObjectsRepo.Annual_Line_GradingSector_page;
import pageObjectsRepo.Annual_Line_OverallOutcome_page;
import pageObjectsRepo.Annual_Line_TraineeReview_page;
import pageObjectsRepo.DiscardBtn_page;
import pageObjectsRepo.FFS1_TraineeReview_page;
import pageObjectsRepo.Day2_Grading_Complete_page;
import pageObjectsRepo.HomeBtn_page;
import pageObjectsRepo.Logout_page;
import pageObjectsRepo.Validation_Annual_Check_Grading_page;
import pageObjectsRepo.Validation_Annual_Line_Home_page;
public class Annual_Line_Check_Test extends BaseClass {
	
	@Test(priority =0,description ="Print all static texts on Home Page")
    public void printHomePageStaticTexts() {
        Validation_Annual_Line_Home_page home = new Validation_Annual_Line_Home_page(driver);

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

	   
	@Test(priority = 1, description = "validate saveBtn and popup msz print without action")
	public void validation_GradingPage_Annual_Line_check_Test()throws InterruptedException {
       
		 Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 
		 Validation_Annual_Check_Grading_page grading = new Validation_Annual_Check_Grading_page(driver);
		 Thread.sleep(10000); 
		 grading.clickNextAndPrintPopUpMszWithoutOperation();
		 System.out.println("sucessfull popup msz print");
		 Assert.assertTrue(grading.areActionButtonsDisplayed(), "next/Discard buttons missing!");
	      
	      grading.printListCrewAllocation();
	      DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		  disBtn.clickOnDiscardBtn(true);
		  Thread.sleep(5000);
		 
	}
	
	@Test(priority = 2, description = "To validate same type app type and selector can't be perform operation")
	public void validateSameTpeSectorAndAppTypeDoesNot_perform_Test()throws InterruptedException {
		
		Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM"); 
	     anlSector.clickNextBtnMszPopupSameTypeApproach_PF_PM();
	     System.out.println("sucessfull get popup message");
	     Thread.sleep(5000);
	     DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
	}
	
	@Test(priority = 3, description = "validateSectorAndAppTypeButton to change one radio button to another Button")
	public void validateSectorAndAppTypeButton_Test()throws InterruptedException {
		
		Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     System.out.println("Successfully changed Sector and App type one button to another button");
	     DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
	    
		
	}
	
	@Test(priority = 4, description = "validate To click Discussion item without perform any operation and popup msz print ")
	public void validateTo_clickOnDiscussion_itemWithoutOperation_Test()throws InterruptedException {
       
		 Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 
		 Annual_Line_GradingSector_page grading = new Annual_Line_GradingSector_page(driver);
		 Thread.sleep(10000); 
		 grading.clickDiscussionItemBtnWithoutOperation();
		 System.out.println("Sucessfull msz whenEver click on discussion items to perform without peration ");
	      
	     DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
		 
	}
	
	@Test(priority = 5, description = "Validate navigation from Discussion Items to Manage Sector after completion")
	public void validateNavigationfromDiscussionItemsto_ManageSectorAfterCompletion_Test()throws InterruptedException {
		
		Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Annual_Line_GradingDiscussion_page discussion=new Annual_Line_GradingDiscussion_page(driver);
	     discussion.clickManageSectorBtn();
	     System.out.println("Sucessfully navigation from Discussion Items to Manage Sector after completion");
	     
	     DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
	    
		
	}
	
	@Test(priority = 5, description = "Validate able to select Grade options (Yes, No, N/A) after completion")
	public void validateSelectableGradeButton_Test()throws InterruptedException {
		
		 Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 System.out.println("Sucess able to select Grade options (Yes, No, N/A) after completion");
		 logPass("All discussion items marked as 'Yes'");
		 
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
   }
	
	
	@Test(priority = 6, description = "Validate navigation change Grade options (Yes, No, N/A) after completion")
	public void validateNavigationChangeFromYesTo_NO_NA_Test()throws InterruptedException {
		
		 Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 discussionPage.selectYesForAllDiscussionItems();
		 Thread.sleep(5000);
		 discussionPage.selectNoForAllDiscussionItems();
		 System.out.println("SucessFul Validate navigation change Grade options (Yes, No, N/A) after completion");
		 logPass("All discussion items marked as 'NO'");
		 
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
   }
	
	
	@Test(priority = 7, description = "Validate able to select Grade options (No,1,2,3,4,5)")
	public void validateAbleToSelectGrade_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 System.out.println("Sucessfully Validate able to select Grade options (No,1,2,3,4,5)");
		 
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
		 
	}
	
	
	@Test(priority = 8, description = "Validate able to change Grade options (No,1,2,3,4,5)")
	public void validateAbleTochangeGrade_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 outcomePage.selectAllGrade_1_with_OB();
		 System.out.println("sucessfully able to change grade from 4 to 1");
		 Thread.sleep(5000);
		 
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
		 
	}
	
	
	@Test(priority = 9, description = "To validate competent and Completed Buttons are clickable ")
	public void EvalidateCompetentAndCompletedBtnClickable()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		
		 //anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     
	    
		 logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 outcomePage.clickCompetent();
		 outcomePage.clickCompleted();
		 System.out.println("sucessful click on Competent and completed buttons");
		
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
		 
	}
	
	
	//********************need to be update due to msz not print disable button Competent
	@Test(priority = 10, description = "to validate competent button is disable when select grade less than 2")
	public void validsateNotAbleToClickCompetentBtn_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 
		 outcomePage.selectAllGrade_1_with_OB();
		 outcomePage.clickTextCompetent();
		 System.out.println("Competent button is disable");
		 Thread.sleep(5000);
		 
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
		 
	}
	
	@Test(priority = 11, description = "Validate adding a comment in the Comment box")
	public void validate_adding_comment_in_CommentBox_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     
	    
		 logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 outcomePage.clickCompetent();
		 outcomePage.clickCompleted();
		 outcomePage.enterAdditionalComment("message is sending sucessfull");
		
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
 }
	
	
	@Test(priority = 12, description = "Validate save button")
	public void validateSaveAndDiscardButton_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		
		// anl.clickGradeButton();
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     
	    
		 logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 outcomePage.clickCompetent();
		 outcomePage.clickCompleted();
		 outcomePage.enterAdditionalComment("message is sending sucessfull");
		 outcomePage.scrollAndClickSaveAndNext();
		 
		 DiscardBtn_page disBtn=new DiscardBtn_page(driver);
		 disBtn.clickOnDiscardBtn(false);
		 Thread.sleep(5000);
 }
	
	@Test(priority = 13, description = "Validate that the Trainee Acknowledgement button is visible and clickable, and print the popup message")
	public void validateTraineeAcknowledgementBtn_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
	     logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 outcomePage.clickCompetent();
		 outcomePage.clickCompleted();
		 outcomePage.scrollAndClickSaveAndNext();
		 logPass("Annual Line Overall Outcome Test completed successfully");
		
		 Annual_Line_TraineeReview_page tr = new Annual_Line_TraineeReview_page(driver);
	        logInfo("Clicking Trainee Acknowledgement and validating popup...");
		    String popupMsg = tr.validateTraineeAcknowledgementPopup();
		    Assert.assertTrue(popupMsg.contains("checking event"), 
		        "Popup message validation failed! Found: " + popupMsg);
		    System.out.println("Successfully clicked on Trainee Acknowledgement Btn");

		    
		    tr.clickOnOverallOutcomeModule();
		    DiscardBtn_page disBtn = new DiscardBtn_page(driver);
		    disBtn.clickOnDiscardBtn(true);
		
 }

	

	@Test(priority = 14, description = "E2E Annual line test")
	public void E2EAnnual_Line_check_Test()throws InterruptedException {
       

        Annual_Line_GradeButton_page anl = new Annual_Line_GradeButton_page(driver);
		 logInfo("Navigating to Annual Line check Grade and clicking on Grade button.");
		 Thread.sleep(5000); 
		 anl.selectCiriculumWithlession("B787 Annual Line Check", "Annual Line Check");
		 anl.clickconfirmGradeButton();
		 logPass("Successful Annual Line check Grade and clicking on Grade button.");
		 
		 Annual_Line_GradingSector_page anlSector = new Annual_Line_GradingSector_page(driver);
		 logInfo("Filling all sectors with AppType = ILS and Role = PM");
		 Thread.sleep(5000);
	     anlSector.fillAllSectors("ILS", "PM");   
	     Thread.sleep(5000);
	     anlSector.selectAppTypeForSector(1, "LOC");
	     anlSector.selectRoleForSector(1, "PF");
	     Thread.sleep(5000);
	     anlSector.clickNext();
	     logPass("Completed Annual Line Grading Test");
	    
		 Annual_Line_GradingDiscussion_page discussionPage = new Annual_Line_GradingDiscussion_page(driver);
		 logInfo("Selecting 'Yes' for all discussion items");
		 discussionPage.selectYesForAllDiscussionItems();
		 discussionPage.clickNext();
		 logPass("All discussion items marked as 'Yes'");
        
		 Annual_Line_OverallOutcome_page outcomePage = new Annual_Line_OverallOutcome_page(driver);
		 logInfo("Starting Annual Line Overall Outcome Test");
		 outcomePage.SelectAllGrade();
		 outcomePage.clickCompetent();
		 outcomePage.clickCompleted();
		 outcomePage.scrollAndClickSaveAndNext();
		 logPass("Annual Line Overall Outcome Test completed successfully");
		
		 Annual_Line_TraineeReview_page tr = new Annual_Line_TraineeReview_page(driver);
		 logInfo("Starting Annual Line Trainee Rewiew Test");
		 tr.scrollAndTraineeAcknowledgement();
		 tr.clickSubmit();
		 logPass("Annual Line Trainee Review Test completed successfully");
   
		 Day2_Grading_Complete_page gc = new Day2_Grading_Complete_page(driver);
		 logInfo("Starting Annual Line Grading complete Test");
		 gc.clickAcknowledgement_Completed_ok();
		 gc.clickComplete_Grading();
		 logPass("Annual Line Trainee Review Test completed successfully");
   
        
 }
}
