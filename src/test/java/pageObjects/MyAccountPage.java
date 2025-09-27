package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath="//h2[text()='My Account']")
	WebElement msgHeading;
	
	@FindBy (xpath="(//a[@class='list-group-item'][normalize-space()='Logout'])[1]")
	WebElement lnklogout;
	
	@FindBy(xpath="//input[@name='search']")
	WebElement txtSearchBox;

	@FindBy(xpath = "//i[@class='fa fa-search']")
	WebElement btnSearch;
	
	
	public boolean isMyAccountPageExists()
	{
		try
		{
		return(msgHeading.isDisplayed());
		}
		catch (Exception e)
		{
			return false;
		}
	}
		
		public void  clickLogout()
		{
			lnklogout.click();
		}
		
		public void Searchbox(String searchProductName)
		{
			txtSearchBox.sendKeys(searchProductName);
		}
		
		public void clickSearch()
		{
			btnSearch.click();
		}
	}
	

