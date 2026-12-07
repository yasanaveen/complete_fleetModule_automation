package approvalsObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PendingRequestBranchTransferObjects {

	WebDriver driver;

	public PendingRequestBranchTransferObjects(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//*[contains(@class,'__JMxF5 ')])[3]")
	WebElement clk_branchTransferTab;

	@FindBy(xpath = "(//*[contains(@class,'__-oA8v')])[1]")
	WebElement clk_firstRecordArrow;

	public void clk_branchtransferTab() {
		clk_branchTransferTab.click();
	}

	public void clk_firstrecord() {
		clk_firstRecordArrow.click();
	}

}
