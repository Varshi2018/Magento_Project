package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	private static WebDriver driver;
	
	public static void initializeDriver() {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
	}
	public static WebDriver getDriver() {
		return driver;
	}
//	public static void quitDriver() {
//		if(driver!=null) {
//			driver.quit();
//		}
	
	public static void quitDriver() {
		driver.quit();
		
	}

}
