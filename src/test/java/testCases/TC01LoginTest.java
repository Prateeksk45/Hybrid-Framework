package testCases;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import pageObjects.HomePage;
import pageObjects.LoginPage;

public class TC01LoginTest extends BaseClass {
	

	@Test (groups={"Sanity"})
	public void Login() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickLoginbtn();
		
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(p.getProperty("email"));
		lp.enterpwd(p.getProperty("password"));
		lp.clickLogin();
		//Assert.assertEquals(hp.isLoginButtonDisplayed(),false,"Login Passed"); or
		Assert.assertFalse(hp.isLoginButtonDisplayed());
	}
 
}
