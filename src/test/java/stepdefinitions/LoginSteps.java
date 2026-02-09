package stepdefinitions;

import io.cucumber.java.en.*;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;
    Properties prop = ConfigReader.initProperties();

    @Given("user is on home page")
    public void user_is_on_home_page() {
    	driver = DriverFactory.driver;
        loginPage = new LoginPage(driver);
        loginPage.openHomePage();
    }

    @When("user clicks on Login_signup button")
    public void user_clicks_on_login_signup_button() {
        loginPage.clickLoginSignup();
    }

    @When("user enters username and password")
    public void user_enters_username_and_password() {
        loginPage.enterLoginCredentials(
        		prop.getProperty("username"),
        	    prop.getProperty("password")
        );
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue(loginPage.isLoggedIn());
    }
}
