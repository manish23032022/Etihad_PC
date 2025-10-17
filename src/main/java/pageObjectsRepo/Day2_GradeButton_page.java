package pageObjectsRepo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import utilis.AppiumUtils;

public class Day2_GradeButton_page {
	
			private AppiumDriver driver;
			AppiumUtils utils;
	 		public Day2_GradeButton_page(AppiumDriver driver) {
	    	
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        utils=new AppiumUtils(driver);
	    }
	    
	 		 @FindBy(xpath = "//XCUIElementTypeOther[@name='tab panel']/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeLink/XCUIElementTypeImage")
			    private WebElement confirmGradeButton;
			    
			    
			    public void selectCiriculumWithlession(String circulumName,String lesion) {
			    WebElement circulumWithDay=driver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + circulumName + "')]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther/XCUIElementTypeStaticText[contains(@name,'" + lesion+ "')]/parent::XCUIElementTypeOther/following-sibling::XCUIElementTypeOther[3]"));
			    	 utils.tapOnElementUsingCenterCordinate(circulumWithDay);
			        
			    }
			    
			  public void clickconfirmGradeButton() {
			        
			    	utils.tapOnElementUsingCenterCordinate(confirmGradeButton);
			    }
			    
		    
	    

}
