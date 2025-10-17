package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;

public class Grading_page {
	
	private AppiumDriver driver;

	 // Constructor to initialize the Appium driver and page factory
     public Grading_page(AppiumDriver driver){
        this.driver = driver;
        // Initialize elements annotated with @FindBy
        PageFactory.initElements(driver, this);
    }
    
 // Using @FindBy annotation to locate elements
    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"TMS\"]/XCUIElementTypeOther[4]/XCUIElementTypeOther[2]/XCUIElementTypeOther[6]")
    private WebElement gradeButton;
	
}
