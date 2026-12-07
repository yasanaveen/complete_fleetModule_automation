package testCases;

import org.testng.annotations.Test;

import approvalsObjects.PendingRequestAssignmentTabObjects;
import approvalsObjects.PendingRequestsObjects;
import pageObjects.AddTyreObjects;

public class PendingRequestAssignmentTabTestclass extends BaseClass {

	@Test
	public void assignmentTabTestclass() {
		AddTyreObjects fl = new AddTyreObjects(driver);
		fl.clickOnFleetModule();
		log.info("Clicked on Fleet Module");

		PendingRequestsObjects pend = new PendingRequestsObjects(driver);
		pend.clk_approvals();
		pend.clk_pendingrequest();

		PendingRequestAssignmentTabObjects ass = new PendingRequestAssignmentTabObjects(driver);
		ass.clk_assignemnTab();
		ass.clk_firstrecord();

	}

}
