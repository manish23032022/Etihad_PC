package pageObjectsRepo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;

public class Validation_Annual_Check_Grading_page {

    private AppiumDriver driver;

    public Validation_Annual_Check_Grading_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Discard']")
    private WebElement discardBtn;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Next']")
    private WebElement nextBtn;

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='You must select Approach Type']")
    private WebElement mszPopup;
    

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='You Must select Atleast one PM  and one PF']")
    private WebElement nextMszPopupSameTypeApproach_PF_PM;

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
    private WebElement okBtn;

    @FindBy(xpath = "//XCUIElementTypeOther[contains(@value,'Select')]")
    private WebElement selectBtn;

    @FindBy(xpath = "//XCUIElementTypeCollectionView/child::XCUIElementTypeCell/XCUIElementTypeButton")
    private List<WebElement> listAppType;   

    public boolean areActionButtonsDisplayed() {
        try {
            return discardBtn.isDisplayed() && nextBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickNextAndPrintPopUpMszWithoutOperation() {
        try {
            if (nextBtn.isDisplayed()) {
                nextBtn.click();
                String msz = mszPopup.getText();
                System.out.println("Popup message: " + msz);
                okBtn.click();
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Next button or popup not handled: " + e.getMessage());
        }
    }
    
    
    public void clickNextBtnMszPopupSameTypeApproach_PF_PM() {
        try {
            if (nextBtn.isDisplayed()) {
                nextBtn.click();
                String msz = nextMszPopupSameTypeApproach_PF_PM.getText();
                System.out.println("Popup message: " + msz);
                okBtn.click();
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Next button or popup not handled: " + e.getMessage());
        }
    }

    

    public void printListCrewAllocation() {
        try {
            if (selectBtn.isDisplayed()) {
                selectBtn.click();

                if (listAppType != null && !listAppType.isEmpty()) {
                    System.out.println("Available Crew Allocations:");
                    for (WebElement list : listAppType) {
                        String visibleText = list.getAttribute("label");
                        System.out.println("→ " + visibleText);
                    }
                } else {
                    System.out.println("[INFO] No Crew Allocation options found.");
                }
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Unable to fetch Crew Allocation list: " + e.getMessage());
        }
    }
}
