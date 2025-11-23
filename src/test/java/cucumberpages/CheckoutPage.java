package cucumberpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	WebDriver driver;
	
	private By basket = By.xpath("//span[@class='counter qty']"); 
	private By checkout = By.id("top-cart-btn-checkout");  
	private By mail = By.id("customer-email");
    private By firstname =By.xpath("//input[@name='firstname']"); 
    private By lastname =By.xpath("//input[@name='lastname']"); 
    private By street =By.xpath("//input[@name='street[0]']"); 
	private By country =By.xpath("//select[@name='country_id']"); 
	private By select =By.xpath("//option[@value='IN']");  
	private By state =By.xpath("//select[@name='region_id']");
	private By tamilnadu =By.xpath("//option[@value='599']"); 
    private By city = By.xpath("//input[@name='city']");
	private By zipcode = By.xpath("//input[@name='postcode']");  
    private By phone = By.xpath("//input[@name='telephone']");   
    private By next = By.xpath("//span[text()='Next']");  

    public CheckoutPage(WebDriver driver) {
    	this.driver = driver;
    }
	
    public void basket () {          //click cart icon]
		 driver.findElement(basket).click();
	 }
	 public void checkout () {         //click checkout button
		 driver.findElement(checkout).click();
	 }
	 public void mail (String em) {         //click checkout button
		 driver.findElement(mail).sendKeys(em);
	 }
	 public void firstname (String fn) {         //click checkout button
		 driver.findElement(firstname).sendKeys(fn);
	 }
	 public void lastname (String ln) {         //click checkout button
		 driver.findElement(lastname).sendKeys(ln);
	 }
	 public void street(String s) {
         driver.findElement(street).sendKeys(s); 
     }    
	 public void country () {         //click country tab
		 driver.findElement(country).click();
	 }
	 public void select () {  
		 driver.findElement(select).click();	 
		 }      
	 public void state () {           //click state name
		 driver.findElement(state).click();
	 }
	 public void tamilnadu () {        // click state tab
		 driver.findElement(tamilnadu).click();
	 }
	 public void city (String c) {          //click city
		 driver.findElement(city).sendKeys(c);;
	 }
	
	 public void zipcode (String z) {             //click zip
		 driver.findElement(zipcode).sendKeys(z);
	 }
	 
	  public void phone (String p) {      //enter phone
		 driver.findElement(phone).sendKeys(p);
	 }
	 
	 public void next () {       // click next button
         driver.findElement(next).click();		
	
 }
}



