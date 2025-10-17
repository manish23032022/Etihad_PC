//package pageObjectsRepo;
//
//import javax.xml.xpath.XPath;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//import io.appium.java_client.AppiumDriver;
//import utilis.AppiumUtils;
//
//public class Day1_page {
//	 private AppiumDriver driver;
//	 AppiumUtils utils;
//	 // Constructor to initialize the Appium driver and page factory
//	    public Day1_page(AppiumDriver driver) {
//	    	
//	        this.driver = driver;
//	        // Initialize elements annotated with @FindBy
//	        PageFactory.initElements(driver, this);
//	        utils=new AppiumUtils(driver);
//	    }
//	    
//	 // Using @FindBy annotation to locate elements
//	    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"TMS\"]/XCUIElementTypeOther[4]/XCUIElementTypeOther[3]/XCUIElementTypeOther[7]")
//	    private WebElement gradeButton;
//	    
////	    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"TMS\"]/XCUIElementTypeOther[4]/XCUIElementTypeOther[2]/XCUIElementTypeOther[6]")
////	    private WebElement gradeButton;
//	                   
//	 // Using @FindBy annotation to locate elements
//	    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"tab panel\"]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeLink/XCUIElementTypeImage")
//	    private WebElement confirmGradeButton;
//	    
//	    public void selectCiriculumWithlession(String circulumName,String lesion) {
//	    	
//	    	WebElement circulumWithDay=driver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'" + circulumName + "')])/../following-sibling::XCUIElementTypeOther/XCUIElementTypeStaticText[contains(@name,'" + lesion + "')]"));
//
//	        utils.tapOnElementUsingCenterCordinate(circulumWithDay);
//	    }
//	    
//	    // Method to click on Grade button
//	    public void clickGradeButton() {
//	        utils.tapOnElementUsingCenterCordinate(gradeButton);
//	    }
//	    
//	 // Method to click on confirmGrade button
//	    public void clickconfirmGradeButton() {
//	        //confirmGradeButton.click();
//	    	utils.tapOnElementUsingCenterCordinate(confirmGradeButton);
//	    }
//	    
//
//}


package pageObjectsRepo;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Day1_page {
	 private AppiumDriver driver;
	 AppiumUtils utils;
	 // Constructor to initialize the Appium driver and page factory
	    public Day1_page(AppiumDriver driver) {
	    	
	        this.driver = driver;
	        // Initialize elements annotated with @FindBy
	        PageFactory.initElements(driver, this);
	        utils=new AppiumUtils(driver);
	    }
	    
	 // Using @FindBy annotation to locate elements
	    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"TMS\"]/XCUIElementTypeOther[4]/XCUIElementTypeOther[3]/XCUIElementTypeOther[7]")
	    private WebElement gradeButton;
	    
//	    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"TMS\"]/XCUIElementTypeOther[4]/XCUIElementTypeOther[2]/XCUIElementTypeOther[6]")
//	    private WebElement gradeButton;
	                   
	 // Using @FindBy annotation to locate elements
	    @FindBy(xpath = "//XCUIElementTypeOther[@name=\"tab panel\"]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeLink/XCUIElementTypeImage")
	    				//XCUIElementTypeOther[@name="tab panel"]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeLink/XCUIElementTypeImage
	    private WebElement confirmGradeButton;
	    
	    
	    public void selectCiriculumWithlession(String circulumName,String lesion) {
	    	
	    	WebElement circulumWithDay=driver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'" + circulumName + "')])/../following-sibling::XCUIElementTypeOther/XCUIElementTypeStaticText[contains(@name,'" + lesion + "')]"));

	        utils.tapOnElementUsingCenterCordinate(circulumWithDay);
	    }
	    
	    // Method to click on Grade button
	    public void clickGradeButton() {
	        utils.tapOnElementUsingCenterCordinate(gradeButton);
	    }
	    
	 // Method to click on confirmGrade button
	    public void clickconfirmGradeButton() {
	        //confirmGradeButton.click();
	    	utils.tapOnElementUsingCenterCordinate(confirmGradeButton);
	    }
	    

}

