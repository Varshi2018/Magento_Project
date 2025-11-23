package stepdefinition;

import org.openqa.selenium.WebDriver;

import cucumberpages.LoginPage;
import io.cucumber.java.en.*;
import utils.DriverFactory;

public class LoginSteps {
	LoginPage login = new LoginPage(DriverFactory.getDriver());
    WebDriver driver;

    
    @Given("User is on the magento2demo home page")
    public void user_is_on_the_magento2demo_home_page() {
    	login.baseurl();
 }

    
    @Given("User launch the browser {string}")
    public void user_launch_the_browser(String url) {
    	DriverFactory.getDriver();
    	DriverFactory.getDriver().get(url);
    }
    

    @When("User clicks on the  link")
    public void user_clicks_on_the_link(String string) {
    	login.signin();
    }

    @When("User enters valid email {string} and password {string}")
    public void user_enters_valid_email_and_password(String email, String password) {
    	login.email(email);
    	login.password(password);
    }

    @When("User clicks on the {string} button")
    public void user_clicks_on_the_button(String string) {
    	login.sign();
    }

    @Then("User should be successfully logged in and redirected to the dashboard")
    public void user_should_be_successfully_logged_in_and_redirected_to_the_dashboard() {
    	login.gettext("LoginSucessfull");
    	
 }
}
