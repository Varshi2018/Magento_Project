package luma.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProceedtoCheckout extends Basepage{

	public ProceedtoCheckout(WebDriver driver) {
		super(driver);
	}
	
	private By basket = By.xpath("//span[@class='counter qty']"); 
	private By checkout = By.id("top-cart-btn-checkout");  
    private By next = By.xpath("//span[text()='Next']");  

	
    public void basket () {          //click cart icon]
		 driver.findElement(basket).click();
	 }
	 public void checkout () {         //click checkout button
		 driver.findElement(checkout).click();
	 }
	 public void next () {       // click next button
		    Wait.until(ExpectedConditions.visibilityOfElementLocated(next)).click();
		
	
 }
}
