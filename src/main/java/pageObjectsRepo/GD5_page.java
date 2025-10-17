package pageObjectsRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;

public class GD5_page {

	private AppiumDriver driver;

	 // Constructor to initialize the Appium driver and page factory
    public GD5_page(AppiumDriver driver){
       this.driver = driver;
       // Initialize elements annotated with @FindBy
       PageFactory.initElements(driver, this);
   }
   
// Using @FindBy annotation to locate elements
   @FindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"ATTENDANCE RECORDS\"])[1]")
   private WebElement AttendanceRecord;
   

   @FindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Course Code')]")
   private WebElement Course_code;
   
   @FindBy(xpath = "//XCUIElementTypeOther[contains(@name,'SEP Instructor')]")
   private WebElement Sep_Instructor;

   @FindBy(xpath = "//XCUIElementTypeTextField[@value='Enter Name']")
   private WebElement EnterNameSepInstructor;
	
}
