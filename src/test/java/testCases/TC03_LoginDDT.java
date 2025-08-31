package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import utilities.DataProviders;

public class TC03_LoginDDT extends BaseClass{
	
	@Test(dataProvider="LoginData", dataProviderClass = DataProviders.class, groups= {"Regression"})
	public void verifyLoginDDT(String email, String pwd, String exp)
	{
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickLoginbtn();
		
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(email);
		lp.enterpwd(pwd);
		lp.clickLogin();
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(!hp.isLoginButtonDisplayed())
			{
				Assert.assertTrue(true);
				hp.clickLogoutbtn();
			}
			else
			{
				Assert.assertTrue(false);

			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(!hp.isLoginButtonDisplayed())
			{
				hp.clickLogoutbtn();
				Assert.assertTrue(false);

			}
			else
			{
				Assert.assertTrue(true);

			}
		}
		
		}catch(Exception e)
		{
			Assert.fail();
		}

	}

}
