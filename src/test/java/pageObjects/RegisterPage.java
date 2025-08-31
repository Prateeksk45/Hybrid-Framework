package pageObjects;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
	
	public RegisterPage(WebDriver driver) 
	{
        super(driver);	
    }

	By txt_firstname = By.xpath("//input[@id='FirstName']");
    By txt_lasttname = By.xpath("//input[@id='LastName']");
    By txt_email = By.xpath("//input[@id='Email']");
    By txt_pwd = By.xpath("//input[@id='Password']");
    By txt_confirmpwd = By.xpath("//input[@id='ConfirmPassword']");
    By btn_register = By.xpath("//button[@id='register-button']");
    By validation_test = By.xpath("//div[@class='result']");
    
    public void enterFirstname(String fn) {
    	driver.findElement(txt_firstname).sendKeys(fn);
    }
    
    public void enterLastname(String ln) {
    	driver.findElement(txt_lasttname).sendKeys(ln);
    
    }
    
    public void enterEmail(String email) {
    	driver.findElement(txt_email).sendKeys(email);
    }
    
    public void enterPwd(String pwd) {
    	driver.findElement(txt_pwd).sendKeys(pwd);
    }
    
    public void enterconfirmPwd(String regenpwd){
    	driver.findElement(txt_confirmpwd).sendKeys(regenpwd);
    }
    
    public void clickRegister() {
    	driver.findElement(btn_register).click();
    }
    
    public String validation() {
    	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	String results = driver.findElement(validation_test).getText();
    	return results;
    }
}
