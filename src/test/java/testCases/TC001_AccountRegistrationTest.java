package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{ 

 @Test(groups= {"Regression","Master"})
 public void verify_account_registration() {
	 
	 logger.info("****Starting TC001");
	 try {
	 HomePage hp=new HomePage(driver);
	 hp.clickMyAccount();
	 logger.info("clicked on Myaccount link");
	 hp.clickRegister();
	 logger.info("clicked on Register link");
	 
	 AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
	 
	 logger.info("Providing customer details");
	 
	 regpage.setFirstName(randomeString().toUpperCase());
	 regpage.setLastName(randomeString().toUpperCase());
	 regpage.setEmail(randomeString()+ "@gmail.com");
	 regpage.setTelephone(randomeNumber());
	 String password=randomeAlphanumeric();
	 regpage.setPassword(password);
	 regpage.setConfirmPassword(password);
	 regpage.setPrivacyPolicy();
	 regpage.clickContinue();
	 logger.info("validating confirmation message");
	 String confmsg=regpage.getConfirmationMsg();
	 
	 //Assert.assertEquals(confmsg,"Your Account Has Been Created!");
	 
	 if(confmsg.equals("Your Account Has Been Created!")) {
		 Assert.assertTrue(true);
	 }
	 else {
		 logger.error("Test failed");
		 logger.debug("Debug logs");
		 Assert.assertTrue(false);
	 }
	 
 }
 catch(Exception e){
	 
	 Assert.fail();
 }
	 logger.info("execution completed");
 
}
}




