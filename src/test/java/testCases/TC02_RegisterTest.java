package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.RegisterPage;

public class TC02_RegisterTest extends BaseClass {
 	
	
	@Test (groups= {"Sanity"})
	public void register() {
		
		logger.info("*** Starting TC02_RegisterTest ***");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickLoginbtn();
		
		logger.info("*** Login Page Displayed ***");
		
		LoginPage lp = new LoginPage(driver);
		lp.register();
		
		logger.info("*** Register Page Displayed ***");

		
		RegisterPage rp = new RegisterPage(driver);
		rp.enterFirstname("test");
		rp.enterLastname("testt");
		rp.enterEmail("test2@gmail.com");
		rp.enterPwd("Test@123");
		rp.enterconfirmPwd("Test@123");
		rp.clickRegister();
		
		logger.info("*** User is Created ***");
		
        Assert.assertEquals(rp.validation(), "Your registration completed");
		}
		catch(Exception e){
			logger.error("Test Failed");
			logger.debug("Debug logs..");
			Assert.fail();
		}
		logger.info("Finished RegisterTest");
	}
	

}
