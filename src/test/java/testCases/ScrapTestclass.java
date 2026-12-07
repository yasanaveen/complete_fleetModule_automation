package testCases;

import org.testng.annotations.Test;

import approvalsObjects.PendingRequestsObjects;
import approvalsObjects.PendingrequestApprovalScrapObjects;
import pageObjects.AddTyreObjects;

public class ScrapTestclass extends BaseClass {

	@Test
	public void scrapTestClass() {
		AddTyreObjects fl = new AddTyreObjects(driver);
		fl.clickOnFleetModule();
		log.info("Clicked on Fleet Module");

		PendingRequestsObjects pend = new PendingRequestsObjects(driver);
		pend.clk_approvals();
		pend.clk_pendingrequest();

		PendingrequestApprovalScrapObjects ob = new PendingrequestApprovalScrapObjects(driver);
		ob.clk_scrap();
		ob.clk_firstRecord();

	}

}
