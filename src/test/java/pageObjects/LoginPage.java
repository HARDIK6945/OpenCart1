package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


//constructor
public class LoginPage extends BasePage{
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	//locator
	@FindBy(id="input-email")
	private WebElement email;
	
	@FindBy(id="input-password")
	private WebElement password;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement login;
	
	
	
	//Action method
	public void enterEmail(String emil) {
		email.sendKeys(emil);
	}
	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}
	public void clickLogin() {
		login.click();
	}
	
	
	

}
