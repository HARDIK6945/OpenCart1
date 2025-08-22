package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.Base;

public class TC001_RegisterTest extends Base {
    
    @Test(groups = {"smoke","master"})
    public void testRegister() {
        logger.info("***** Starting TC001_RegisterTest *****");
        logger.debug("This is a debug log message");
        
        try {
            HomePage hp = new HomePage(driver);  
            hp.clickMyAcc();
            hp.clickregister();
            logger.info("Clicked on MyAccount Link.. ");
            
            RegisterPage rp = new RegisterPage(driver);
            logger.info("Providing customer details...");

            rp.enterFirstName(generateRandomAlphabet());
            rp.enterLastName(generateRandomAlphabet());
            rp.enterEmail(generateRandomAlphabet() + System.currentTimeMillis() + "@gmail.com");
            rp.enterTelephone(generateRandomNumber());
            
            String str = generateRandomString();
            rp.enterPassword(str);
            rp.confirmPassword(str);
            rp.selectNewsletterYes();
            rp.acceptPrivacyPolicy();
            rp.clickContinue();

            logger.info("Validating expected message..");
            Assert.assertEquals(rp.getConfirmationMessage(), "Your Account Has Been Created!");

        } catch (Exception e) {
            logger.error("Test failed", e);
            Assert.fail("Test failed: " + e.getMessage());
        } finally {
            logger.info("***** Finished TC001_RegisterTest *****");
        }
    }
}
