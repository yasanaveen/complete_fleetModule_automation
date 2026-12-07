package testCases;

import org.testng.annotations.Test;

import approvalsObjects.PendingRequestsObjects;
import pageObjects.AddTyreObjects;

public class PendingRequestTestclass extends BaseClass {

	@Test
	public void pendingrequest() {

		AddTyreObjects fl = new AddTyreObjects(driver);
		fl.clickOnFleetModule();
		log.info("Clicked on Fleet Module");

		PendingRequestsObjects pend = new PendingRequestsObjects(driver);
		pend.clk_approvals();
		pend.clk_pendingrequest();
		pend.clk_firstrecord();
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
