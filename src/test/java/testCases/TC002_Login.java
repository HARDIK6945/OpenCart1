package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyaccPage;
import testBase.Base;

public class TC002_Login extends Base {   // class name = TC002_Login
    Properties p = new Properties();

    // Constructor with same name as class
    public TC002_Login() {
        super();  // calls Base class constructor if needed
    }

    @Test(groups = {"regression","master"})
    public void testLogin() {
        try {
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties");
            p.load(fis);
        } catch (IOException e) {
            logger.error("Failed to load config.properties: " + e.getMessage());
        }

        WebDriver driver = super.driver;

        logger.info("Visiting My Account page...");
        HomePage hp = new HomePage(driver);
        hp.clickMyAcc();
        hp.clicklogin();

        logger.info("Entering credentials...");
        LoginPage lp = new LoginPage(driver);
        lp.enterEmail(p.getProperty("email"));
        lp.enterPassword(p.getProperty("password"));
        lp.clickLogin();

        MyaccPage mc = new MyaccPage(driver);
        logger.info("Validating login...");

        String actualMsg = mc.getmsg();
        String expectedMsg = "My Account";

        logger.info("Validating login...");
        if (!actualMsg.equals(expectedMsg)) {
            logger.error("❌ Login validation FAILED");
            logger.error("Expected: " + expectedMsg + " | Actual: " + actualMsg);
        }
        Assert.assertEquals(actualMsg, expectedMsg, "Login validation failed!");
        logger.info("✅ Login validation PASSED");
    }
}
