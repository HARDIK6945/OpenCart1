package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage{
    
    WebDriver driver;
    
    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    // Locator with PageFactory
    @FindBy(xpath = "//span[text()='My Account']")
    private WebElement myAccount;

    @FindBy(linkText = "Register")
     private WebElement register;

    @FindBy(linkText = "Login")
     private WebElement login;
    
    // Action method
    
    public void clickMyAcc() {
        myAccount.click();
    }
    
    public void clickregister() {
        register.click();
    }
    public void clicklogin() {
        login.click();
    }
}
