package luma.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchProduct  extends Basepage{

	public SearchProduct(WebDriver driver) {
		super(driver);
	}
	
	private By searchbar = By.id("search");	
	private By searchicon = By.xpath("//button[@title='Search']");
	private By result = By.xpath("//div[@class='message notice']");
	private By whatsnew = By.id("ui-id-2");
	private By fproduct = By.xpath("//a[@class='product-item-link']");
	private By size = By.xpath("//div[@aria-label='28']");
    private By colour = By.id("option-label-color-93-item-49");
	private By atc = By.id("product-addtocart-button");
    private By women = By.id("ui-id-3");
	private By second = By.xpath("//a[@title='Breathe-Easy Tank']");
	private By medium = By.id("option-label-size-144-item-168");
	private By colour1 = By.id("option-label-color-93-item-57");
	private By atc1 = By.id("product-addtocart-button");
	
	
	public void searchbar(String enter ) { //enter product in search bar
		driver.findElement(searchbar).sendKeys(enter);
	}
	public void searchicon() {  //click search icon
		driver.findElement(searchicon).click();
	}
	public void result() {   //get text
	String search =	driver.findElement(result).getText();
     System.out.println(search);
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
	public void women() {    //click women menu
		driver.findElement(women).click();
	}
	public void second() {    //select second product
		driver.findElement(second).click();
	}
	public void medium() {    //select size
		driver.findElement(medium).click();
	}
	public void colour1() {    //select color
		driver.findElement(colour1).click();
	}
	public void atc1( ) {    //Click add to cart button
		driver.findElement(atc1).click();
		if(driver.getPageSource().contains("Breathe-Easy Tank")) {
		System.out.println("Product Added to the Cart!!");
	}



	}

}
