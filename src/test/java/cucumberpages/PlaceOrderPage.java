package cucumberpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PlaceOrderPage {
	WebDriver driver;
	
	private By order = By.xpath("//span[text()='PlaceOrder']");
	
	public PlaceOrderPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void order() {
		driver.findElement(order).click();
	}

}
