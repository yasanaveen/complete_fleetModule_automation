package fleetOverviewScreens;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FleetOverviewScreenObjects {

	WebDriver driver;

	public FleetOverviewScreenObjects(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[contains(@class,'bar__NKQgh  ')]")
	WebElement vehicle_inputsearch;

	public void inputsearch() {
		vehicle_inputsearch.click();
	}

}
