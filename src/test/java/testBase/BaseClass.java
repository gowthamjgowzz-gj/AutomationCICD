package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public WebDriver driver;
	public  Logger logger; //Log4j
	public Properties p;
	
	
	
	@Parameters ({"os", "browser"})
	@BeforeClass
	public void setup(String os , String browser) throws IOException {
		
		FileReader file = new FileReader("/Users/gowtham/Desktop/Upskill /OpenCartV7594/src/test/resources/config.properties");
		p = new Properties();
		p.load(file);
		
		logger =LogManager.getLogger(this.getClass());
		
		switch(browser.toLowerCase())
		{
		
		case "Chrome" : driver = new ChromeDriver(); break;
		//case "microsoftedge": driver = new EdgeDriver(); break;
		//case "firefox" driver = new FirefoxDriver(); break;
		//default : System.out.println("Invalid Browser name"); return;
		}
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL")); // Reading URL from properties file
		driver.manage().window().maximize();
	}
	

	public String randomString() {
		String generatedstring = RandomStringUtils.randomAlphabetic(6);
		return generatedstring;

	}

	public String randomNumber() {
		String genTel = RandomStringUtils.randomNumeric(10);
		return genTel;

	}

	public String randomAlphaNumeric() {
		String genstr = RandomStringUtils.randomAlphabetic(4);
		String gennum = RandomStringUtils.randomNumeric(4);
		return (genstr + "@" + gennum);

	}
	
	// @AfterClass
	public void teardown()
	{
		driver.quit();
	}

}
