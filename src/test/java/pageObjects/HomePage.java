package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	By btn_login = By.xpath("//a[@class='ico-login']");
	By btn_logout = By.xpath("//a[normalize-space()='Log out']");

	
	
	public void clickLoginbtn() 
	{
		driver.findElement(btn_login).click();
    }
	
	public void clickLogoutbtn() 
	{
		driver.findElement(btn_logout).click();
    }
	
	public boolean isLoginButtonDisplayed() {
	    try {
	        return driver.findElement(btn_login).isDisplayed();
	    } catch (Exception e) {
	        return false; // Element not found or not displayed
	    }
	} 
}
