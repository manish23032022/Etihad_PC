package pageObjectsRepo;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private AppiumDriver driver;

    // Using @FindBy annotation to locate elements
    @FindBy(xpath = "//XCUIElementTypeTextField")
    private WebElement usernameField;

    @FindBy(xpath = "//XCUIElementTypeSecureTextField")
    private WebElement passwordField;

    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"Sign In\"]")
    private WebElement loginButton;
    
    @FindBy(xpath = "//XCUIElementTypeOther[@value=\"Select an Authenticator\"]")
    private WebElement AuthenticButton;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"Security Question\"]")
    private WebElement SelectAuthentic;
    
    @FindBy(xpath = "//XCUIElementTypeSecureTextField")
    private WebElement AuthenticField;
    
    @FindBy(xpath = "//XCUIElementTypeButton[@name=\"Verify\"]")
    private WebElement VerifyButton;

    @FindBy(xpath = "//div[@class='error-message']")
    private WebElement errorMessage;
    
    
    @FindBy(xpath = "//XCUIElementTypeStaticText[@name='Logout']")
    private WebElement logoutButton;
    
    
  //XCUIElementTypeStaticText[@name="Logout"]
    // Constructor to initialize the Appium driver and page factory
    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        // Initialize elements annotated with @FindBy
        PageFactory.initElements(driver, this);
    }

    // Method to enter username
    public void enterUsername(String username) {
        usernameField.clear(); // Clear the field before entering
        usernameField.sendKeys(username);
    }

    // Method to enter password
    public void enterPassword(String password) {
        passwordField.clear(); // Clear the field before entering
        passwordField.sendKeys(password);
    }

    // Method to click the login button
    public void clickLoginButton() {
        loginButton.click();
    }

    // Method to click the Authentication box button
    public void ClickAuthenticButton() {
        AuthenticButton.click();
    }

    // Method to Select or click the Authentic security question
    public void SelectAuthenticSecurity() {
        SelectAuthentic.click();
    }

    // Method to enter security Answer
    public void enterAuthentic(String securityAnswer) {
        passwordField.clear(); // Clear the field before entering
        passwordField.sendKeys(securityAnswer);
    }

    // Method to click the verify button
    public void ClickVerifyButton() {
        VerifyButton.click();
    }

    // Method to verify if the error message is displayed
    public boolean isErrorMessageDisplayed() {
        return errorMessage.isDisplayed();
    }
    
    public void logoutIfLoggedIn() {
        try {
            if (logoutButton.isDisplayed()) {
                logoutButton.click();
                System.out.println("✅ Logged out successfully.");
            }
        } catch (Exception e) {
            System.out.println(" Logout button not visible or already logged out: " + e.getMessage());
        }
    }


    // Combine actions to login
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
