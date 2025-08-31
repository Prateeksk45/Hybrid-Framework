package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	By txt_email = By.xpath("//input[@id='Email']");
	By txt_pwd = By.xpath("//input[@id='Password']");
	By btn_login = By.xpath("//button[normalize-space()='Log in']");
	
	By btn_register = By.xpath("//button[normalize-space()='Register']");

	
	
	public void enterEmail(String email) {
		driver.findElement(txt_email).sendKeys(email);
	}
	
	public void enterpwd(String pwd) {
		driver.findElement(txt_pwd).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(btn_login).click();
	}

	public void register() {
		driver.findElement(btn_register).click();
	}
	
	

}



