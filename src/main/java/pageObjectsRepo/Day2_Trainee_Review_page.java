package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Day2_Trainee_Review_page {
    
    private AppiumDriver driver;
    AppiumUtils utils;

    public Day2_Trainee_Review_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Trainee Acknowledgement']")
    private WebElement traineeAcknowledgement;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Submit']")
    private WebElement instructorAcknowledgementSubmit;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
    private WebElement trainee1AcknowledgementOk;

    public void scrollAndClickTraineeAcknowledgement() {
        utils.scrollDownToElementByText("Trainee Acknowledgement");
        utils.click(traineeAcknowledgement);
    }

    public void clickInstructorAcknowledgementSubmit() {
        utils.click(instructorAcknowledgementSubmit);
    }

    public void clickTrainee1AcknowledgementOk() {
        utils.click(trainee1AcknowledgementOk);
    }

//    // Combined method that uses the sequence
//    public void completeTraineeReviewFlow() {
//        scrollAndClickTraineeAcknowledgement();
//        clickInstructorAcknowledgementSubmit();
//        clickTrainee1AcknowledgementOk();
//        clickInstructorAcknowledgementSubmit(); // Reuse the same method again
//    }
}
