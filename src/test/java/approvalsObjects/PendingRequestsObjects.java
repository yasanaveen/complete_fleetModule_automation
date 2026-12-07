package approvalsObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PendingRequestsObjects {

	public WebDriver driver;

	public PendingRequestsObjects(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[text()='Approvals']")
	WebElement clk_approvalsBtn;

	@FindBy(xpath = "//*[contains(@class,'__xaiOU')]")
	WebElement clk_pendingRequestcard;

	@FindBy(xpath = "(//*[contains(@class,'__-oA8v')])[1]")
	WebElement clk_firstrecord;

	public void clk_approvals() {
		clk_approvalsBtn.click();
	}

	public void clk_pendingrequest() {
		clk_pendingRequestcard.click();
	}

	public void clk_firstrecord() {
		clk_firstrecord.click();
	}
	
	
	
	
	
	
	
	
	
	

}
