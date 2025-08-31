//package testCases;
//
//import java.io.FileReader;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Parameters;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//
//public class BaseClass {
//
//public WebDriver driver;
//public Logger logger;
//Properties p;
//	
//
//    @BeforeClass 
//    @Parameters({"browser"})
//	public void setup(String br) throws IOException
//	{
//    	
//    	//Loading config.properties file
//    	FileReader file = new FileReader("./src//test//resources//config.properties");
//    	p = new Properties();
//    	p.load(file);
//    	
//    	logger =LogManager.getLogger(this.getClass());
//    	
//		switch(br.toLowerCase())
//		{
//		case "chrome" : driver = new ChromeDriver();break;
//		case "edge" : driver = new EdgeDriver();break;
//		case "firefox" : driver = new FirefoxDriver();break;
//        //default :System.out.println("Invalid browser name..");break;
//
//		}
//		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		//driver.get("https://demo.nopcommerce.com");
//		driver.get(p.getProperty("appURL"));  //Reading URL from properties file
//		
//		driver.manage().window().maximize();
//	}
//	
//	@AfterClass
//	public void tearDown()
//	{
//		driver.quit();
//	}
//}

package testCases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {

    protected WebDriver driver;
    protected Logger logger;
    protected Properties p;

    @BeforeClass
    @Parameters({"browser"})
    public void setup(String br) throws IOException {

        // Load config.properties file
        FileReader file = new FileReader("./src/test/resources/config.properties");
        p = new Properties();
        p.load(file);

        logger = LogManager.getLogger(this.getClass());

        switch (br.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("❌ Invalid browser: " + br);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ✅ Getter so utilities can use driver
    public WebDriver getDriver() {
        return driver;
    }
}
