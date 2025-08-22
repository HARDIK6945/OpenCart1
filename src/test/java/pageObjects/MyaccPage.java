package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyaccPage extends BasePage {
	WebDriver driver;
	
public MyaccPage(WebDriver driver) {
	super(driver);
}
@FindBy(xpath="//h2[text()='My Account']")
 private WebElement msg;
@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
WebElement lnkLogout;

public String getmsg() {
	return msg.getText();
}
public boolean isMyAccountPageExists()   // MyAccount Page heading display status
{
	try {
		return (msg.isDisplayed());
	} catch (Exception e) {
		return (false);
	}
}

public void clickLogout() {
	lnkLogout.click();

}


}

