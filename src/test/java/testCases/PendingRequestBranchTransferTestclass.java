package testCases;

import org.testng.annotations.Test;

import approvalsObjects.PendingRequestBranchTransferObjects;
import approvalsObjects.PendingRequestsObjects;
import pageObjects.AddTyreObjects;

public class PendingRequestBranchTransferTestclass extends BaseClass {

	@Test
	public void branchtransferTestClass() {

		AddTyreObjects fl = new AddTyreObjects(driver);
		fl.clickOnFleetModule();
		log.info("Clicked on Fleet Module");

		PendingRequestsObjects pend = new PendingRequestsObjects(driver);
		pend.clk_approvals();
		pend.clk_pendingrequest();

		PendingRequestBranchTransferObjects branch = new PendingRequestBranchTransferObjects(driver);
		branch.clk_branchtransferTab();
		branch.clk_firstrecord();

	}

}
