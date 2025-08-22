package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    // Constructor
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // ===== Locators =====
    @FindBy(id = "input-firstname")
    private WebElement firstNameInput;

    @FindBy(id = "input-lastname")
    private WebElement lastNameInput;

    @FindBy(id = "input-email")
    private WebElement emailInput;

    @FindBy(id = "input-telephone")
    private WebElement telephoneInput;

    @FindBy(id = "input-password")
    private WebElement passwordInput;

    @FindBy(id = "input-confirm")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//input[@name='newsletter' and @value='1']")
    private WebElement newsletterYesRadio;

    @FindBy(xpath = "//input[@name='newsletter' and @value='0']")
    private WebElement newsletterNoRadio;

    @FindBy(name = "agree")
    private WebElement privacyPolicyCheckbox;

    @FindBy(xpath = "//input[@value='Continue']")
    private WebElement continueButton;

    // ===== Confirmation message locator =====
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    private WebElement confirmationMessage;


    // ===== Actions / Methods =====
    public void enterFirstName(String fname) {
        firstNameInput.clear();
        firstNameInput.sendKeys(fname);
    }

    public void enterLastName(String lname) {
        lastNameInput.clear();
        lastNameInput.sendKeys(lname);
    }

    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterTelephone(String phone) {
        telephoneInput.clear();
        telephoneInput.sendKeys(phone);
    }

    public void enterPassword(String pwd) {
        passwordInput.clear();
        passwordInput.sendKeys(pwd);
    }

    public void confirmPassword(String cpwd) {
        confirmPasswordInput.clear();
        confirmPasswordInput.sendKeys(cpwd);
    }

    public void selectNewsletterYes() {
        newsletterYesRadio.click();
    }

    public void selectNewsletterNo() {
        newsletterNoRadio.click();
    }

    public void acceptPrivacyPolicy() {
        if (!privacyPolicyCheckbox.isSelected()) {
            privacyPolicyCheckbox.click();
        }
    }

    public void clickContinue() {
        continueButton.click();
    }

    // ===== Capture Confirmation Message =====
    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }
}
