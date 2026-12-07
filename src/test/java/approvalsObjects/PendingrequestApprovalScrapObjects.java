package approvalsObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PendingrequestApprovalScrapObjects {
	
	
	WebDriver driver;
	public PendingrequestApprovalScrapObjects(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	@FindBy(xpath="(//*[contains(@class,'__JMxF5 ')])[4]")
	WebElement clk_scrap;
	
	@FindBy(xpath="//*[contains(@class,'__-oA8v')]")
	WebElement clk_firstRecord;
	
	
	public void clk_scrap()
	{
		clk_scrap.click();
	}
	
	public void clk_firstRecord()
	{
		clk_firstRecord.click();
	}
	
	
	

}
