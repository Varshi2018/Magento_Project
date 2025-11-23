package luma.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends Basepage{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	private By create = By.xpath("//a[@href='https://magento2demo.firebearstudio.com/customer/account/create/']");
	private By fname = By.id("firstname");
	private By lname = By.id("lastname");
	private By email = By.id("email_address");
	private By pwd = By.id("password");
	private By confirmpwd = By.id("password-confirmation");
    private By click = By.xpath("//button[@title='Create an Account']");

    public void createaccount (){
    	driver.findElement(create).click();
    	}
	
    public void firstname (String name1){
    	driver.findElement(fname).sendKeys(name1);
    	}
    public void lastname (String name2 ){
    	driver.findElement(lname).sendKeys(name2);
    	}
    public void mail (String mail ){
    	driver.findElement(email).sendKeys(mail);
    	}
    public void password (String pwd1 ){
    	driver.findElement(pwd).sendKeys(pwd1);
    	}
    public void confirmation (String pwd2 ){
    	driver.findElement(confirmpwd).sendKeys(pwd2);
    	}
    public void click (){
    	driver.findElement(click).click();
    	if (driver.getPageSource().contains("There is already an account with this email address")) {
            System.out.println("Sucefully Created an Account!!");
   	}
    }
}
