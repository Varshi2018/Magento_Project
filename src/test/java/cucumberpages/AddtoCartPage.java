package cucumberpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddtoCartPage {
	WebDriver driver;
	
	private By whatsnew = By.id("ui-id-2");
	private By fproduct = By.xpath("//a[@class='product-item-link']");
	private By size = By.xpath("//div[@aria-label='28']");
    private By colour = By.id("option-label-color-93-item-49");
	private By atc = By.id("product-addtocart-button");

	public AddtoCartPage(WebDriver driver) {
		this.driver = driver;
	}
	public void whatsnew() {    //click what's new menu
		driver.findElement(whatsnew).click();
	}
	public void fproduct() {   //click first product
		driver.findElement(fproduct).click();
	}
	
	public void size() {   //select size
		driver.findElement(size).click();
	}
	public void colour() {   //select color
		driver.findElement(colour).click();
	}
	public void atc() {    //click add to cart 
		driver.findElement(atc).click();
	}

}
