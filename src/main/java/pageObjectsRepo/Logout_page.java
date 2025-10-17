package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;

public class Logout_page {
	private AppiumDriver driver;

    public Logout_page(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//XCUIElementTypeStaticText[@name='Logout']")
    private WebElement logoutBtn;


    @FindBy(xpath ="//XCUIElementTypeButton[@name='Yes']")
    private WebElement logoutYesPopupBtn;
    
    public void clickLogoutBtn() {
    	logoutBtn.click();
    	
    }
}
