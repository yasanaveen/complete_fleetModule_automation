package approvalsObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PendingRequestAssignmentTabObjects {

	WebDriver driver;

	public PendingRequestAssignmentTabObjects(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[text()='Assignment']")
	WebElement clk_assignmentTab;

	@FindBy(xpath = "(//*[contains(@class,'__-oA8v')])[1]")
	WebElement clk_firstRecordArrow;

	public void clk_assignemnTab() {
		clk_assignmentTab.click();
	}

	public void clk_firstrecord() {
		clk_firstRecordArrow.click();
	}

}
