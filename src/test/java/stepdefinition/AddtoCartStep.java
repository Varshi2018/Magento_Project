package stepdefinition;

import org.openqa.selenium.WebDriver;

import cucumberpages.AddtoCartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverFactory;

public class AddtoCartStep {
	AddtoCartPage cart = new AddtoCartPage(DriverFactory.getDriver());
    WebDriver driver;


	
	@Given("User click the what'snew menu button")
    public void user_click_the_what_snew_menu_button() {
		cart.whatsnew();
}

@When("User selects the first product and navigate to the product page")
public void user_selects_the_first_product_and_navigate_to_the_product_page() {
        cart.fproduct();
}

@When("User chooses size {string} and color {string}")
public void user_chooses_size_and_color(String string, String string2) {
	   cart.size();
}

@When("User clicks on {string}")
public void user_clicks_on(String string) {
	cart.colour();
}

@Then("Product should be added successfully to the cart")
public void product_should_be_added_successfully_to_the_cart() {
	cart.atc();
}



}
