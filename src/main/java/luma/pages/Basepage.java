  package luma.pages;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Basepage {
	
	protected WebDriver driver;
	protected WebDriverWait Wait;
 
	public Basepage(WebDriver driver) {
		this.driver = driver;
		this.Wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

}
