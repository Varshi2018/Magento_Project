package stepdefinition;

import org.openqa.selenium.WebDriver;

import cucumberpages.PlaceOrderPage;
import io.cucumber.java.en.*;
import utils.DriverFactory;

public class PlaceOrderSteps {
    PlaceOrderPage order = new PlaceOrderPage(DriverFactory.getDriver());
    WebDriver driver;


@Given("User is on the shippind and payment review page")
public void user_is_on_the_shippind_and_payment_review_page() {


}

@When("User click the next button it will navigate to the place order page")
public void user_click_the_next_button_it_will_navigate_to_the_place_order_page() {


}

@When("User  check the address and shipping details")
public void user_check_the_address_and_shipping_details() {


}

@When("User click the place order button")
public void user_click_the_place_order_button() {
	order.order();


}

@Then("User order placed sucesfully")
public void user_order_placed_sucesfully() {


}




}
