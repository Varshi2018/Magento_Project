package luma.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Signin extends Basepage{

	public Signin(WebDriver driver) {
		super(driver);
	}
	private By signin = By.xpath("//a[text()='Sign In']");
	private By email = By.id("email");
	private By password = By.id("password");
	private By sign = By.xpath("//button[@class='action login primary']");
	private By gettext = By.xpath("//span[text()='Welcome, Test MagentoUser!']");
	
	public void signin() {
		driver.findElement(signin).click();
	}
	public void email(String mail) {
		driver.findElement(email).sendKeys(mail);
	}
	public void password(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	public void sign() {
		driver.findElement(sign).click();
	}
	public void gettext(String text) {
		String print =driver.findElement(gettext).getText();
		System.out.println(print);	
		}

}

