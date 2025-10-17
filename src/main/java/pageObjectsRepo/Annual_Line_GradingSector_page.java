package pageObjectsRepo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Annual_Line_GradingSector_page {
    private AppiumDriver driver;
    AppiumUtils utils;

    // Constructor
    public Annual_Line_GradingSector_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtils(driver);
    }

    //  All AppType dropdowns (one for each sector row)
    @FindBy(xpath = "//XCUIElementTypeOther[contains(@value,'Select') or contains(@value,'ILS')]")
    private List<WebElement> appTypeDropdowns;

    //  All PM buttons (one for each sector row)
    @FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'PM')]")
    private List<WebElement> pmButtons;

    //  All PF buttons (one for each sector row)
    @FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'PF')]")
    private List<WebElement> pfButtons;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name='Next']")
    private WebElement nextButton;
    

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='You Must select Atleast one PM  and one PF']")
    private WebElement nextMszPopupSameTypeApproach_PF_PM;
    

    @FindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
    private WebElement okBtn;
    

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Discussion Items']")
    private WebElement DiscussionItemBtn;
    

    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='You must Select Sector Details']")
    private WebElement popUpMszDiscussionItemBtnWithouOperation;
    
  

    // ===============================
    // Methods Manish
    // ===============================

    // Select AppType for a given sector index
    public void selectAppTypeForSector(int index, String appTypeName) {
        if (index < appTypeDropdowns.size()) {
            WebElement appType = appTypeDropdowns.get(index);
            utils.tapOnElementUsingCenterCordinate(appType);

            // Select required AppType (e.g., ILS, RNAV etc.)
            WebElement option = driver.findElement(
                org.openqa.selenium.By.xpath("//XCUIElementTypeButton[contains(@name,'" + appTypeName + "')]")
            );
            utils.tapOnElementUsingCenterCordinate(option);
        }
    }

    // Select PM or PF for a given sector index
    public void selectRoleForSector(int index, String role) {
        if (role.equalsIgnoreCase("PM") && index < pmButtons.size()) {
            utils.tapOnElementUsingCenterCordinate(pmButtons.get(index));
        } else if (role.equalsIgnoreCase("PF") && index < pfButtons.size()) {
            utils.tapOnElementUsingCenterCordinate(pfButtons.get(index));
        }
    }

    // Fill all sectors with same AppType & Role
    public void fillAllSectors(String appTypeName, String role) {
        for (int i = 0; i < appTypeDropdowns.size(); i++) {
            selectAppTypeForSector(i, appTypeName);
            selectRoleForSector(i, role);
        }
    }
    
    public void clickNext() {
        utils.tapOnElementUsingCenterCordinate(nextButton);
    }
    
    public void clickNextBtnMszPopupSameTypeApproach_PF_PM() {
        try {
            if (nextButton.isDisplayed()) {
                nextButton.click();
                String msz = nextMszPopupSameTypeApproach_PF_PM.getText();
                System.out.println("Popup message: " + msz);
                okBtn.click();
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Next button or popup not handled: " + e.getMessage());
        }
    }
    
    public void clickDiscussionItemBtnWithoutOperation() {
    	try {
            if (DiscussionItemBtn.isDisplayed()) {
            	DiscussionItemBtn.click();
                String msz = popUpMszDiscussionItemBtnWithouOperation.getText();
                System.out.println("Popup message: " + msz);
                okBtn.click();
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Next button or popup not handled: " + e.getMessage());
        }
    }
    
}
