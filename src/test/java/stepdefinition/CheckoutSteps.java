package stepdefinition;

import org.openqa.selenium.WebDriver;

import cucumberpages.CheckoutPage;
import io.cucumber.java.en.*;
import utils.DriverFactory;

public class CheckoutSteps {
    CheckoutPage checkout = new CheckoutPage(DriverFactory.getDriver());
    WebDriver driver;
    
       @Given("User click the cart icon button")
   public void user_click_the_cart_icon_button() {
   	checkout.basket();
    }

    @Given("it will navigate to the proceed to checkout page")
    public void it_will_navigate_to_the_proceed_to_checkout_page() {
    }

    @When("User click the proceed to checkout button")
    public void user_click_the_proceed_to_checkout_button() {
    	checkout.checkout();
   }


    @When("User enter the {string}, {string}, {string}")
    public void user_enter_the(String mail, String fname, String lname) {
    	checkout.mail(mail);
   	checkout.firstname(fname);
    	checkout.lastname(lname);
    }

    @When("User enter the {string} and {string}")
    public void user_enter_the_and(String street, String country) {
    	checkout.street(street);
    	checkout.country();
   	checkout.select();
    }

    @When("User enter the 'statename\"")
    public void user_enter_the_statename() {
    	checkout.state();
    	checkout.tamilnadu();
    }

    @When("User enter the {string}, {string}, {string}, {string}")
    public void user_enter_the(String state, String city, String zipcode, String phone) {
    	checkout.state();
    	checkout.select();
    	checkout.city(city);
    	checkout.tamilnadu();
    	checkout.zipcode(zipcode);
    	checkout.phone(phone);
    }

    @Then("User click the next button")
    public void user_click_the_next_button() {
    	checkout.next();
    }


}	
	
	