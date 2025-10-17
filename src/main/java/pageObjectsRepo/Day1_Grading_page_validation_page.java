package pageObjectsRepo;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Day1_Grading_page_validation_page {

    public Day1_Grading_page_validation_page(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='ELECTRONIC GRADING SYSTEM']")
    public WebElement gradingSystemTitle;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Grading']")
    public WebElement gradingTab;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Overall Outcome']")
    public WebElement overallOutcomeTab;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Trainee Review']")
    public WebElement traineeReviewTab;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Grading Complete']")
    public WebElement gradingCompleteTab;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='History']")
    public WebElement historyTab;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Save and Next']")
    public WebElement saveAndNextButton;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Discard']")
    public WebElement discardButton;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Logout']")
    public WebElement logoutButton;

    @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Etihad Airways')]")
    public WebElement footerText;
}
