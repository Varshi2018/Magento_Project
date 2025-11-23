package luma.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Placeorder extends Basepage {

	public Placeorder(WebDriver driver) {
		super(driver);
	}
	private By discount = By.xpath("//span[text()='Apply Discount Code']");
	private By code = By.id("discount-code");
	private By click = By.xpath("//span[text()='Apply Discount']");
	private By placeorder = By.xpath("//span[text()='Place Order']");
	private By purchase = By.xpath("//span[text()='Thank you for your purchase!']");

	
	
	public void discount() {    //click discount tab
		driver.findElement(discount).click();
	}
	public void code (String dcode) {    //enter wrong code
		driver.findElement(code).sendKeys(dcode);
	}
	public void click( ) {
		driver.findElement(click).click();
	}
	public void placeorder() {//click place order button
		driver.findElement(placeorder).click();
   }
	public void purchase(String s) {
		String sucess = driver.findElement(purchase).getText();
		System.out.println(sucess);
	}
	
	
	public void teardown() {
		driver.quit();
	}
}
