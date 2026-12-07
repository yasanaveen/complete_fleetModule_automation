package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FleetMgmtListOfVehiclesObjects {

	public WebDriver driver;

	public FleetMgmtListOfVehiclesObjects(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[contains(@class,'__GvXg1')]")
	WebElement clk_listOfVehicles;

	public void clk_listOfvehicles() {
		clk_listOfVehicles.click();
	}
	
	
	
	
	
	
	
	
	
	
	

}
