package luma.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import luma.pages.RegisterPage;
import luma.pages.Placeorder;
import luma.pages.ProceedtoCheckout;
import luma.pages.SearchProduct;
import luma.pages.Signin;

public class MegantoTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://magento2demo.firebearstudio.com");
		Thread.sleep(1000);
		    
		//login page
		RegisterPage login = new RegisterPage(driver) ;
		login.createaccount();
		login.firstname("Test");
		login.lastname("MagentoUser");
		login.mail("test.magento2demo@gmail.com");
		login.password("Magento2demo@123");
		login.confirmation("Magento2demo@123");
		Thread.sleep(1000);
        login.click();
        
        //sign in
        Signin sign = new Signin(driver);
        sign.signin();
        sign.email("test.magento2demo@gmail.com");
        sign.password("Magento2demo@123");
		Thread.sleep(5000);
        sign.sign();
		Thread.sleep(5000);
		sign.gettext("text");
  
        //search product
        SearchProduct search = new SearchProduct(driver);
        search.searchbar("Tees");
        search.searchicon();
        search.result();
		Thread.sleep(5000);
		search.whatsnew();
		search.fproduct();
        search.size();
		search.colour();
		search.atc();
		Thread.sleep(5000);
		search.women();
		search.second();
		search.medium();
		search.colour1();
		search.atc1();

		//proceed to checkout
		ProceedtoCheckout checkout = new ProceedtoCheckout(driver);
		Thread.sleep(5000);
        checkout.basket();
		checkout.checkout();
		
	    //place order
		Placeorder order = new Placeorder(driver);
		checkout.next();
		Thread.sleep(5000);
        order.discount();
		order.code("CBD00567");
		order.click();
		Thread.sleep(5000);
        order.placeorder();
		Thread.sleep(5000);
        order.purchase("s");
    	order.teardown();
		
	}

}
