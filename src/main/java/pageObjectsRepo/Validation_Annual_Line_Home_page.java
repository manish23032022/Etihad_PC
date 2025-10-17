package pageObjectsRepo;



import base.BaseClass;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Validation_Annual_Line_Home_page {
	
	private AppiumDriver driver;

    public Validation_Annual_Line_Home_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Page Title
    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='ELECTRONIC GRADING SYSTEM']")
    public WebElement gradingSystemTitle;

    // Trainer ID label (Welcome text with ID)
    @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Welcome')]")
    public WebElement trainerIdLabel;

    // Training Scheduled Lessons label
    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Training Scheduled Lessons']")
    public WebElement trainingScheduleLabel;

    // Table headers
    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Sch. Date']")
    public WebElement schDateHeader;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Device']")
    public WebElement deviceHeader;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Curriculum']")
    public WebElement curriculumHeader;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Lesson']")
    public WebElement lessonHeader;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Trainees']")
    public WebElement traineesHeader;
    
    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Single Event Forms']")
    public WebElement singleEventFormsButton;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Logout']")
    public WebElement logoutButton;


}
