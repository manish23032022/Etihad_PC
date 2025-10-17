package pageObjectsRepo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Annual_Line_GradingDiscussion_page {
    private AppiumDriver driver;
    AppiumUtils utils;

    // Constructor
    public Annual_Line_GradingDiscussion_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }

    // All "Yes" buttons for discussion items
    @FindBy(xpath = "//XCUIElementTypeOther[@name='Yes']")
    private List<WebElement> yesButtons;
    
    @FindBy(xpath = "//XCUIElementTypeOther[@name='No']")
    private List<WebElement> noButtons;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='Next']")
    private WebElement nextButton;
    

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Manage Sectors']")
    private WebElement manageSectorBtn;

    // Click all "Yes" buttons
    public void selectYesForAllDiscussionItems() {
        for (WebElement yesButton : yesButtons) {
            utils.tapOnElementUsingCenterCordinate(yesButton);
        }
    }
    
    public void selectNoForAllDiscussionItems() {
        for (WebElement button : noButtons) {
            utils.tapOnElementUsingCenterCordinate(button);
        }
    }
    
    public void clickNext() {
        utils.tapOnElementUsingCenterCordinate(nextButton);
    }
    
    public void clickManageSectorBtn() {
        manageSectorBtn.click();
    }
    
}
